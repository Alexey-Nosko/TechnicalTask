--liquibase formatted sql
--changeset Alexey Nosko localFilePath:v1.0/contacts.sql

CREATE SEQUENCE contacts_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE contacts
(
    id    BIGINT DEFAULT NEXT VALUE FOR contacts_seq PRIMARY KEY,
    phone VARCHAR(255),
    email VARCHAR(255)
);