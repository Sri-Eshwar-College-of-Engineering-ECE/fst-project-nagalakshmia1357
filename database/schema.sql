-- ============================================================
-- RENTAL PROPERTY MANAGEMENT SYSTEM - DATABASE SCHEMA
-- ============================================================

CREATE DATABASE IF NOT EXISTS rental_management;
USE rental_management;

-- ------------------------------------------------------------
-- 1. USERS & ROLES
-- ------------------------------------------------------------
CREATE TABLE roles (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    name    ENUM('OWNER','MANAGER','TENANT') NOT NULL UNIQUE
);

CREATE TABLE users (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name     VARCHAR(100) NOT NULL,
    email         VARCHAR(100) NOT NULL UNIQUE,
    phone         VARCHAR(20),
    password_hash VARCHAR(255) NOT NULL,
    role_id       BIGINT NOT NULL,
    is_active     BOOLEAN DEFAULT TRUE,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- ------------------------------------------------------------
-- 2. PROPERTIES
-- ------------------------------------------------------------
CREATE TABLE properties (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    owner_id         BIGINT NOT NULL,
    title            VARCHAR(150) NOT NULL,
    address          VARCHAR(255) NOT NULL,
    city             VARCHAR(100) NOT NULL,
    state            VARCHAR(100),
    zip_code         VARCHAR(20),
    property_type    ENUM('APARTMENT','HOUSE','COMMERCIAL','VILLA') NOT NULL,
    size_sqft        DECIMAL(10,2),
    bedrooms         INT,
    bathrooms        INT,
    rent_amount      DECIMAL(12,2) NOT NULL,
    deposit_amount   DECIMAL(12,2),
    status           ENUM('AVAILABLE','OCCUPIED','MAINTENANCE','INACTIVE') DEFAULT 'AVAILABLE',
    description      TEXT,
    image_url        VARCHAR(500),
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (owner_id) REFERENCES users(id)
);

-- ------------------------------------------------------------
-- 3. TENANTS & LEASES
-- ------------------------------------------------------------
CREATE TABLE tenants (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id             BIGINT NOT NULL UNIQUE,
    emergency_contact   VARCHAR(100),
    emergency_phone     VARCHAR(20),
    id_proof_type       VARCHAR(50),
    id_proof_number     VARCHAR(100),
    occupation          VARCHAR(100),
    monthly_income      DECIMAL(12,2),
    credit_score        INT DEFAULT 0,
    risk_level          ENUM('LOW','MEDIUM','HIGH') DEFAULT 'LOW',
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE leases (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id         BIGINT NOT NULL,
    tenant_id           BIGINT NOT NULL,
    start_date          DATE NOT NULL,
    end_date            DATE NOT NULL,
    monthly_rent        DECIMAL(12,2) NOT NULL,
    security_deposit    DECIMAL(12,2),
    rent_due_day        INT DEFAULT 1,
    late_fee_percent    DECIMAL(5,2) DEFAULT 5.00,
    status              ENUM('ACTIVE','EXPIRED','TERMINATED','PENDING') DEFAULT 'PENDING',
    agreement_pdf_url   VARCHAR(500),
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (property_id) REFERENCES properties(id),
    FOREIGN KEY (tenant_id)   REFERENCES tenants(id)
);

-- ------------------------------------------------------------
-- 4. RENT PAYMENTS
-- ------------------------------------------------------------
CREATE TABLE rent_payments (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    lease_id        BIGINT NOT NULL,
    amount_due      DECIMAL(12,2) NOT NULL,
    amount_paid     DECIMAL(12,2),
    late_fee        DECIMAL(12,2) DEFAULT 0.00,
    due_date        DATE NOT NULL,
    paid_date       DATE,
    payment_method  ENUM('CASH','BANK_TRANSFER','UPI','CHEQUE','ONLINE') DEFAULT 'ONLINE',
    transaction_ref VARCHAR(100),
    status          ENUM('PENDING','PAID','PARTIAL','OVERDUE') DEFAULT 'PENDING',
    notes           TEXT,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (lease_id) REFERENCES leases(id)
);

-- ------------------------------------------------------------
-- 5. MAINTENANCE REQUESTS
-- ------------------------------------------------------------
CREATE TABLE maintenance_requests (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id     BIGINT NOT NULL,
    tenant_id       BIGINT,
    title           VARCHAR(200) NOT NULL,
    description     TEXT,
    category        ENUM('PLUMBING','ELECTRICAL','HVAC','STRUCTURAL','APPLIANCE','OTHER') NOT NULL,
    priority        ENUM('LOW','MEDIUM','HIGH','EMERGENCY') DEFAULT 'MEDIUM',
    status          ENUM('OPEN','IN_PROGRESS','RESOLVED','CANCELLED') DEFAULT 'OPEN',
    estimated_cost  DECIMAL(12,2),
    actual_cost     DECIMAL(12,2),
    assigned_to     VARCHAR(100),
    image_url       VARCHAR(500),
    opened_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    resolved_at     TIMESTAMP,
    FOREIGN KEY (property_id) REFERENCES properties(id),
    FOREIGN KEY (tenant_id)   REFERENCES tenants(id)
);

-- ------------------------------------------------------------
-- 6. EXPENSES
-- ------------------------------------------------------------
CREATE TABLE expenses (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id   BIGINT NOT NULL,
    category      ENUM('MAINTENANCE','TAX','INSURANCE','UTILITY','MANAGEMENT','OTHER') NOT NULL,
    amount        DECIMAL(12,2) NOT NULL,
    description   VARCHAR(255),
    expense_date  DATE NOT NULL,
    receipt_url   VARCHAR(500),
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (property_id) REFERENCES properties(id)
);

-- ------------------------------------------------------------
-- 7. NOTIFICATIONS
-- ------------------------------------------------------------
CREATE TABLE notifications (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    type        ENUM('RENT_REMINDER','MAINTENANCE_UPDATE','LEASE_EXPIRY','PAYMENT_CONFIRM','GENERAL') NOT NULL,
    channel     ENUM('EMAIL','SMS','WHATSAPP','IN_APP') NOT NULL,
    subject     VARCHAR(255),
    message     TEXT NOT NULL,
    is_sent     BOOLEAN DEFAULT FALSE,
    sent_at     TIMESTAMP,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- ------------------------------------------------------------
-- 8. AI RENT PREDICTIONS
-- ------------------------------------------------------------
CREATE TABLE rent_predictions (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id         BIGINT NOT NULL,
    predicted_rent      DECIMAL(12,2) NOT NULL,
    current_rent        DECIMAL(12,2) NOT NULL,
    confidence_score    DECIMAL(5,2),
    factors             JSON,
    predicted_at        TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (property_id) REFERENCES properties(id)
);

-- ------------------------------------------------------------
-- 9. AUDIT LOG
-- ------------------------------------------------------------
CREATE TABLE audit_log (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT,
    action      VARCHAR(100) NOT NULL,
    entity_type VARCHAR(50),
    entity_id   BIGINT,
    old_value   JSON,
    new_value   JSON,
    ip_address  VARCHAR(45),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ------------------------------------------------------------
-- SEED DATA
-- ------------------------------------------------------------
INSERT INTO roles (name) VALUES ('OWNER'), ('MANAGER'), ('TENANT');
