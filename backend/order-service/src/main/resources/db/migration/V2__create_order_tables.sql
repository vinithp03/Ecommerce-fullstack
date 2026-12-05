-- Create tables mapped by Order and OrderItem.
-- V1 was already applied by Flyway and is intentionally left unchanged.

CREATE TABLE orders (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT,
    total_price DOUBLE,
    status VARCHAR(255),
    created_at DATETIME(6),
    updated_at DATETIME(6),
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE order_items (
    id BIGINT NOT NULL AUTO_INCREMENT,
    product_id BIGINT,
    product_name VARCHAR(255),
    product_image VARCHAR(255),
    quantity INT,
    price DOUBLE,
    order_id BIGINT,
    PRIMARY KEY (id),
    INDEX idx_order_items_order_id (order_id),
    CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id) REFERENCES orders (id)
) ENGINE=InnoDB;
