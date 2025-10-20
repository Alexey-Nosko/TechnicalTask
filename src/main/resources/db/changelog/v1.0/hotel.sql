--liquibase formatted sql
--changeset Alexey Nosko localFilePath:v1.0/hotel.sql

CREATE SEQUENCE hotel_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE hotel
(
    id              BIGINT DEFAULT NEXT VALUE FOR hotel_seq PRIMARY KEY,
    name            VARCHAR(255) NOT NULL,
    description     VARCHAR(255),
    brand           VARCHAR(255) NOT NULL,
    address_id      BIGINT       NOT NULL,
    contacts_id     BIGINT       NOT NULL,
    arrival_time_id BIGINT       NOT NULL,
    CONSTRAINT fk_hotel_address FOREIGN KEY (address_id) REFERENCES address (id),
    CONSTRAINT fk_hotel_contacts FOREIGN KEY (contacts_id) REFERENCES contacts (id),
    CONSTRAINT fk_hotel_arrival_time FOREIGN KEY (arrival_time_id) REFERENCES arrival_time (id)
);