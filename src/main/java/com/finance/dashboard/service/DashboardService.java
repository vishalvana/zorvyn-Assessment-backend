package com.finance.dashboard.service;

import com.finance.dashboard.dto.response.CategoryBreakdownResponse;
import com.finance.dashboard.dto.response.DashboardSummaryResponse;
import com.finance.dashboard.dto.response.TransactionResponse;
import com.finance.dashboard.dto.response.TrendResponse;
import com.finance.dashboard.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Month;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public DashboardSummaryResponse getSummary() {
        BigDecimal totalIncome = transactionRepository.sumTotalIncome();
        BigDecimal totalExpenses = transactionRepository.sumTotalExpenses();
        BigDecimal netBalance = totalIncome.subtract(totalExpenses);
        long totalTransactions = transactionRepository.countAllActive();

        return DashboardSummaryResponse.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .netBalance(netBalance)
                .totalTransactions(totalTransactions)
                .build();
    }

    public List<CategoryBreakdownResponse> getCategoryBreakdown() {
        List<Object[]> raw = transactionRepository.getCategoryBreakdown();

        BigDecimal grandTotal = raw.stream()
                .map(r -> (BigDecimal) r[1])
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<CategoryBreakdownResponse> result = new ArrayList<>();
        for (Object[] row : raw) {
            String category = row[0].toString();
            BigDecimal total = (BigDecimal) row[1];
            double percentage = grandTotal.compareTo(BigDecimal.ZERO) == 0
                    ? 0
                    : total.divide(grandTotal, 4, RoundingMode.HALF_UP)
                           .multiply(BigDecimal.valueOf(100))
                           .doubleValue();
            result.add(new CategoryBreakdownResponse(category, total, percentage));
        }
        return result;
    }

    public List<TrendResponse> getMonthlyTrends() {
        List<Object[]> raw = transactionRepository.getMonthlyTrend();

        // Consolidate income and expense per year-month into one TrendResponse
        Map<String, TrendResponse> trendMap = new LinkedHashMap<>();

        for (Object[] row : raw) {
            int year = ((Number) row[0]).intValue();
            int month = ((Number) row[1]).intValue();
            String type = row[2].toString();
            BigDecimal total = (BigDecimal) row[3];
            String key = year + "-" + String.format("%02d", month);
            String label = Month.of(month).name().substring(0, 3) + " " + year;

            trendMap.putIfAbsent(key, TrendResponse.builder()
                    .period(label)
                    .income(BigDecimal.ZERO)
                    .expense(BigDecimal.ZERO)
                    .net(BigDecimal.ZERO)
                    .build());

            TrendResponse tr = trendMap.get(key);
            if ("INCOME".equals(type)) {
                tr.setIncome(total);
            } else {
                tr.setExpense(total);
            }
            tr.setNet(tr.getIncome().subtract(tr.getExpense()));
        }

        return new ArrayList<>(trendMap.values());
    }

    public List<TransactionResponse> getRecentTransactions() {
        return transactionRepository
                .findTop10ByOrderByCreatedAtDesc(PageRequest.of(0, 10))
                .stream()
                .map(TransactionResponse::from)
                .toList();
    }
}
