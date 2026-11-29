-- One row per chain. Taking the next index is a single UPDATE ... RETURNING,
-- which takes a row lock, so concurrent allocations on one chain are serialized.
CREATE TABLE IF NOT EXISTS derivation_counters (
        chain_id   BIGINT PRIMARY KEY,
        next_index BIGINT NOT NULL DEFAULT 0 CHECK (next_index >= 0)
);