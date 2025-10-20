--liquibase formatted sql
--changeset Alexey Nosko localFilePath:v1.0/arrivalTime.sql

CREATE SEQUENCE arrival_time_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE arrival_time
(
    id        BIGINT DEFAULT NEXT VALUE FOR arrival_time_seq PRIMARY KEY,
    check_in  TIME,
    check_out TIME
);