--liquibase formatted sql
--changeset Alexey Nosko localFilePath:v1.0/hotel_amenities.sql

CREATE TABLE hotel_amenities
(
    hotel_id     BIGINT NOT NULL,
    amenities_id BIGINT NOT NULL,
    PRIMARY KEY (hotel_id, amenities_id),
    CONSTRAINT fk_hotel_amenities_hotel FOREIGN KEY (hotel_id) REFERENCES hotel (id),
    CONSTRAINT fk_hotel_amenities_amenities FOREIGN KEY (amenities_id) REFERENCES amenities (id)
);