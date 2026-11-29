CREATE TABLE IF NOT EXISTS address_requests (
        request_id       TEXT PRIMARY KEY,
        chain_id         BIGINT NOT NULL,
        derivation_index BIGINT NOT NULL,
        address          TEXT   NOT NULL,
        created_at       TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (chain_id, derivation_index),
    UNIQUE (chain_id, address)
);