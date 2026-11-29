CREATE TABLE IF NOT EXISTS watched_addresses (
    chain_id BIGINT NOT NULL,
    address  TEXT   NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (chain_id, address)
);