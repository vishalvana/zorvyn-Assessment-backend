package com.finance.dashboard.repository;

import com.finance.dashboard.entity.Transaction;
import com.finance.dashboard.enums.TransactionCategory;
import com.finance.dashboard.enums.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    // --- Filtered listing ---
    @Query("SELECT t FROM Transaction t WHERE " +
           "(:type IS NULL OR t.type = :type) AND " +
           "(:category IS NULL OR t.category = :category) AND " +
           "(:from IS NULL OR t.date >= :from) AND " +
           "(:to IS NULL OR t.date <= :to)")
    Page<Transaction> findWithFilters(
            @Param("type") TransactionType type,
            @Param("category") TransactionCategory category,
            @Param("from") LocalDate from,
            @Param("to") LocalDate to,
            Pageable pageable);

    // --- Dashboard aggregations ---
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = 'INCOME'")
    BigDecimal sumTotalIncome();

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = 'EXPENSE'")
    BigDecimal sumTotalExpenses();

    @Query("SELECT COUNT(t) FROM Transaction t")
    long countAllActive();

    // Category breakdown — returns Object[] {category, total}
    @Query("SELECT t.category, SUM(t.amount) FROM Transaction t GROUP BY t.category ORDER BY SUM(t.amount) DESC")
    List<Object[]> getCategoryBreakdown();

    // Monthly trend — returns Object[] {year, month, type, total}
    @Query("SELECT EXTRACT(YEAR FROM t.date), EXTRACT(MONTH FROM t.date), t.type, SUM(t.amount) " +
           "FROM Transaction t " +
           "GROUP BY EXTRACT(YEAR FROM t.date), EXTRACT(MONTH FROM t.date), t.type " +
           "ORDER BY EXTRACT(YEAR FROM t.date) DESC, EXTRACT(MONTH FROM t.date) DESC")
    List<Object[]> getMonthlyTrend();

    // Recent 10 transactions
    @Query("SELECT t FROM Transaction t ORDER BY t.createdAt DESC")
    List<Transaction> findTop10ByOrderByCreatedAtDesc(Pageable pageable);
}
