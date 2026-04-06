    INSERT INTO users (id, name, email, password, role, status, created_at, updated_at)
    VALUES (RANDOM_UUID(), 'Amit Kapoor', 'admin@finance.com',
            '$2a$10$slYQmyNdgzCmeE7qZpnWge3HPY7KcSIPPJzYLDxGsdjZfYJiCbFoS',
            'ADMIN', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (id, name, email, password, role, status, created_at, updated_at)
VALUES (RANDOM_UUID(), 'Priya Sharma', 'analyst@finance.com',
        '$2a$10$slYQmyNdgzCmeE7qZpnWge3HPY7KcSIPPJzYLDxGsdjZfYJiCbFoS',
        'ANALYST', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO users (id, name, email, password, role, status, created_at, updated_at)
VALUES (RANDOM_UUID(), 'Rahul Kumar', 'viewer@finance.com',
        '$2a$10$slYQmyNdgzCmeE7qZpnWge3HPY7KcSIPPJzYLDxGsdjZfYJiCbFoS',
        'VIEWER', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 85000.00, 'INCOME', 'SALARY', '2024-04-01',
        'April salary', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 18000.00, 'INCOME', 'FREELANCE', '2024-04-12',
        'Web project payment', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 25000.00, 'EXPENSE', 'RENT', '2024-04-03',
        'Office rent April', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 4200.00, 'EXPENSE', 'FOOD', '2024-04-07',
        'Monthly groceries', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 3100.00, 'EXPENSE', 'UTILITIES', '2024-04-15',
        'Electricity bill', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 1800.00, 'EXPENSE', 'TRANSPORT', '2024-04-10',
        'Fuel and cab', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 85000.00, 'INCOME', 'SALARY', '2024-03-01',
        'March salary', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 12000.00, 'INCOME', 'FREELANCE', '2024-03-18',
        'Logo design project', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 25000.00, 'EXPENSE', 'RENT', '2024-03-03',
        'Office rent March', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 5500.00, 'EXPENSE', 'HEALTHCARE', '2024-03-22',
        'Medical checkup', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 3200.00, 'EXPENSE', 'ENTERTAINMENT', '2024-03-28',
        'Team outing', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO transactions (id, amount, type, category, date, notes, deleted, created_by, created_at, updated_at)
VALUES (RANDOM_UUID(), 2000.00, 'EXPENSE', 'FOOD', '2024-03-14',
        'Team lunch', false, (SELECT id FROM users WHERE email = 'admin@finance.com'),
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
