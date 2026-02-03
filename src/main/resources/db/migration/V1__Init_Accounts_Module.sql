CREATE SCHEMA IF NOT EXISTS accounts;

CREATE TABLE IF NOT EXISTS accounts.sellers (
    id UUID PRIMARY KEY,
    nickname VARCHAR(255) NOT NULL,
    reputation_level VARCHAR(50),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
