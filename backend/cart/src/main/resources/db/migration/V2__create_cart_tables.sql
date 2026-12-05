-- Create tables mapped by CartItem and OrderBinItem.
-- V1 was already applied by Flyway and is intentionally left unchanged.

CREATE TABLE cart_items (
    id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    image VARCHAR(255),
    item_name VARCHAR(255),
    company VARCHAR(255),
    original_price INT,
    current_price INT,
    discount_percentage INT,
    return_period INT,
    delivery_date DATE,
    sku VARCHAR(255),
    quantity INT NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE order_bin (
    id BIGINT NOT NULL AUTO_INCREMENT,
    order_id BIGINT,
    user_id BIGINT,
    product_id BIGINT,
    image VARCHAR(255),
    item_name VARCHAR(255),
    original_price INT,
    current_price INT,
    discount_percentage INT,
    return_period INT,
    delivery_date DATE,
    sku VARCHAR(255),
    quantity INT NOT NULL,
    moved_at DATETIME(6),
    PRIMARY KEY (id)
) ENGINE=InnoDB;
