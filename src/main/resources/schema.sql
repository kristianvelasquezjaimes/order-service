CREATE TABLE ORDERS (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT,
    amount DOUBLE,
    description VARCHAR(255),
    status VARCHAR(50)
);
