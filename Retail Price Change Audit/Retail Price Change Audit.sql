CREATE DATABASE retail_audit;
USE retail_audit;

CREATE TABLE product_price (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    cost_price DECIMAL(10,2),
    selling_price DECIMAL(10,2)
);

CREATE TABLE price_audit (
    audit_id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT,
    old_price DECIMAL(10,2),
    new_price DECIMAL(10,2),
    changed_by VARCHAR(100),
    changed_at DATETIME
);

INSERT INTO product_price
VALUES
(1, 'Laptop', 40000, 45000),
(2, 'Mobile', 10000, 12000),
(3, 'Keyboard', 500, 800),
(4, 'Mouse', 200, 350),
(5, 'Monitor', 8000, 10000);

SELECT * FROM product_price;


USE retail_audit;

-- =========================================
-- TASK 1: AFTER UPDATE TRIGGER
-- Purpose: Record every successful product
-- price change in the price_audit table.
-- OLD stores the previous value.
-- NEW stores the updated value.
-- =========================================

DELIMITER //

CREATE TRIGGER after_price_update
AFTER UPDATE ON product_price
FOR EACH ROW
BEGIN
    INSERT INTO price_audit
    (product_id, old_price, new_price, changed_by, changed_at)
    VALUES
    (
        OLD.product_id,
        OLD.selling_price,
        NEW.selling_price,
        USER(),
        NOW()
    );
END //

DELIMITER ;


-- =========================================
-- TASK 2: BEFORE UPDATE TRIGGER
-- Purpose: Prevent selling price from
-- being lower than the product cost price.
-- =========================================

DELIMITER //

CREATE TRIGGER before_price_update
BEFORE UPDATE ON product_price
FOR EACH ROW
BEGIN
    IF NEW.selling_price < NEW.cost_price THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Selling price cannot be below cost price';
    END IF;
END //

DELIMITER ;


-- =========================================
-- TEST 1: VALID PRICE UPDATE
-- Expected: Update successful.
-- =========================================

UPDATE product_price
SET selling_price = 49000
WHERE product_id = 1;


-- =========================================
-- TEST 2: INVALID PRICE UPDATE
-- Expected: Error because price is below cost.
-- =========================================

UPDATE product_price
SET selling_price = 35000
WHERE product_id = 1;


-- =========================================
-- VERIFICATION 1: CHECK PRODUCT DETAILS
-- =========================================

SELECT * FROM product_price;


-- =========================================
-- VERIFICATION 2: CHECK AUDIT HISTORY
-- =========================================

SELECT * FROM price_audit;


-- =========================================
-- VERIFICATION 3: CHECK CREATED TRIGGERS
-- =========================================

SHOW TRIGGERS;


-- =========================================
-- VERIFICATION 4: CHECK TRIGGERS USING
-- INFORMATION_SCHEMA
-- =========================================

SELECT
    TRIGGER_NAME,
    EVENT_MANIPULATION,
    EVENT_OBJECT_TABLE,
    ACTION_TIMING
FROM information_schema.TRIGGERS
WHERE TRIGGER_SCHEMA = 'retail_audit';

-- Task 3: Test a single-row update.
-- Only one product price is updated.
-- Expected: One audit record is generated.

UPDATE product_price
SET selling_price = 50000
WHERE product_id = 1;

-- Verify the updated product
SELECT * FROM product_price
WHERE product_id = 1;

-- Verify the audit record
SELECT * FROM price_audit
WHERE product_id = 1;

-- Test a multi-row update.
-- Three product prices are updated together.
-- Expected: Three separate audit records are generated.

UPDATE product_price
SET selling_price = selling_price + 100
WHERE product_id IN (2, 3, 4);

-- Verify updated product prices
SELECT * FROM product_price
WHERE product_id IN (2, 3, 4);

-- Verify audit records
SELECT * FROM price_audit
WHERE product_id IN (2, 3, 4);

-- Test whether the BEFORE UPDATE trigger
-- blocks prices below cost.
-- Expected: Entire statement fails.

UPDATE product_price
SET selling_price = 100
WHERE product_id IN (2, 3, 4);

-- Verify all product prices
SELECT * FROM product_price;

-- Verify all audit records
SELECT * FROM price_audit;


-- Task 4: Risks and limitations of triggers.
-- 1. Hidden Logic: Triggers execute automatically,
-- making application behaviour difficult to understand
-- and debug.
--
-- 2. Cascading Effects: One trigger can cause additional
-- database operations, making execution difficult to track.
--
-- Application Code:
-- Complex business logic such as payment processing,
-- discount calculation and email notifications is better
-- handled in application code.



-- Task 5: Display all triggers available
-- in the retail_audit database schema.

SELECT
    TRIGGER_NAME,
    EVENT_MANIPULATION,
    EVENT_OBJECT_TABLE,
    ACTION_TIMING,
    ACTION_STATEMENT
FROM information_schema.TRIGGERS
WHERE TRIGGER_SCHEMA = 'retail_audit';

-- OR

-- Display all triggers in the current database.

SHOW TRIGGERS;
