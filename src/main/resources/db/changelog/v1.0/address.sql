--liquibase formatted sql
--changeset Alexey Nosko localFilePath:v1.0/address.sql

CREATE SEQUENCE address_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE address
(
    id           BIGINT DEFAULT NEXT VALUE FOR address_seq PRIMARY KEY,
    house_number VARCHAR(255),
    street       VARCHAR(255),
    city         VARCHAR(255),
    country      VARCHAR(255),
    post_code    VARCHAR(255)
);