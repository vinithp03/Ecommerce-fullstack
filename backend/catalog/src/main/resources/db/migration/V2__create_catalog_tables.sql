-- Create the Catalog tables expected by the JPA entities.
-- V1 was already recorded by Flyway but is empty, so this is a new migration.

CREATE TABLE rating (
    id BIGINT NOT NULL AUTO_INCREMENT,
    stars DOUBLE,
    `count` INT,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE products (
    id BIGINT NOT NULL AUTO_INCREMENT,
    image VARCHAR(255),
    company VARCHAR(255) NOT NULL,
    item_name VARCHAR(255) NOT NULL,
    original_price INT,
    current_price INT,
    discount_percentage INT,
    return_period INT,
    delivery_date VARCHAR(255),
    rating_id BIGINT,
    section VARCHAR(255),
    sku VARCHAR(40) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_sku UNIQUE (sku),
    CONSTRAINT uk_products_rating_id UNIQUE (rating_id),
    INDEX idx_company (company),
    INDEX idx_item_name (item_name),
    INDEX idx_section (section),
    CONSTRAINT fk_products_rating
        FOREIGN KEY (rating_id) REFERENCES rating (id)
) ENGINE=InnoDB;
