--liquibase formatted sql
--changeset Alexey Nosko localFilePath:v1.0/amenities.sql

CREATE SEQUENCE amenities_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE amenities
(
    id   BIGINT DEFAULT NEXT VALUE FOR amenities_seq PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);