CREATE TABLE products
(
    id             BIGSERIAL PRIMARY KEY,
    account_number VARCHAR(255) NOT NULL UNIQUE,
    balance        NUMERIC(19, 2),
    product_type   VARCHAR(50),
    user_id        BIGINT,
    CONSTRAINT fk_products_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);