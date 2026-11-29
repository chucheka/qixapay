
CREATE INDEX ledger_lines_account_idx ON ledger_lines (account_id);
CREATE INDEX ledger_lines_entry_idx   ON ledger_lines (entry_id);

-- Rule 1: every entry balances per asset, checked when the transaction commits
CREATE FUNCTION assert_entry_balanced() RETURNS trigger LANGUAGE plpgsql AS $$
DECLARE unbalanced_asset TEXT;
BEGIN
    SELECT assets INTO unbalanced_asset
    FROM ledger_lines
    WHERE entry_id = NEW.entry_id
    GROUP BY asset
    HAVING SUM(CASE direction WHEN 'DEBIT' THEN amount ELSE -amount END) <> 0
    LIMIT 1;
    IF unbalanced_asset IS NOT NULL THEN
        RAISE EXCEPTION 'journal entry % is unbalanced in asset %', NEW.entry_id, unbalanced_asset;
    END IF;
    RETURN NULL;
END $$;

CREATE CONSTRAINT TRIGGER ledger_lines_balanced
    AFTER INSERT ON ledger_lines
    DEFERRABLE INITIALLY DEFERRED
    FOR EACH ROW EXECUTE FUNCTION assert_entry_balanced();

-- Rule 2: ensure ledger entry is append-only
CREATE FUNCTION forbid_mutation() RETURNS trigger LANGUAGE plpgsql AS $$
BEGIN
    RAISE EXCEPTION '% is append-only', TG_TABLE_NAME;
END $$;

CREATE TRIGGER journal_entries_append_only BEFORE UPDATE OR DELETE ON journal_entries
    FOR EACH ROW EXECUTE FUNCTION forbid_mutation();
CREATE TRIGGER ledger_lines_append_only BEFORE UPDATE OR DELETE ON ledger_lines
    FOR EACH ROW EXECUTE FUNCTION forbid_mutation();

-- Rule 3: balances are derived. A balance counts positive on the account's normal side.
CREATE VIEW account_balances AS
SELECT a.id AS account_id, a.code, a.asset,
       COALESCE(SUM(CASE WHEN l.direction = a.normal_side THEN l.amount ELSE -l.amount END), 0) AS balance
FROM accounts a
         LEFT JOIN ledger_lines l ON l.account_id = a.id
GROUP BY a.id, a.code, a.asset;

CREATE INDEX holds_open_idx ON holds (account_id) WHERE state = 'active';

-- At most one live credit per deposit
CREATE UNIQUE INDEX one_active_credit_per_deposit
    ON deposit_credits (deposit_id) WHERE state IN ('credited', 'final');

-- deposits
CREATE INDEX idx_deposits_account_id ON deposits (account_id);

-- finality sweeper: only scan deposits that can still change
CREATE INDEX idx_deposits_open_state ON deposits (state)
    WHERE state IN ('DETECTED', 'CREDITED');

-- deposit_credits
CREATE INDEX idx_deposit_credits_credit_entry_id ON deposit_credits (credit_entry_id);
CREATE INDEX idx_deposit_credits_reversal_entry_id ON deposit_credits (reversal_entry_id)
    WHERE reversal_entry_id IS NOT NULL;

-- reorg scans: credits that are not yet final, by block
CREATE INDEX idx_deposit_credits_open_block ON deposit_credits (block_number)
    WHERE state = 'CREDITED';

-- users
CREATE INDEX idx_users_org_id ON users (org_id);

-- kyc_cases
CREATE INDEX idx_kyc_cases_org_id ON kyc_cases (org_id);
CREATE INDEX idx_kyc_cases_status ON kyc_cases (status)
    WHERE status IN ('SUBMITTED', 'NEEDS_REVIEW');

-- accounts
CREATE INDEX idx_accounts_org_id ON accounts (org_id);

-- journal_entries
CREATE INDEX idx_journal_entries_correlation_id ON journal_entries (correlation_id);
CREATE INDEX idx_journal_entries_reversal_of ON journal_entries (reversal_of)
    WHERE reversal_of IS NOT NULL;

-- ledger_lines
CREATE INDEX idx_ledger_lines_entry_id ON ledger_lines (entry_id);
CREATE INDEX idx_ledger_lines_account_id_id ON ledger_lines (account_id, id);

-- holds
CREATE INDEX idx_holds_account_id_state ON holds (account_id, state);
CREATE INDEX idx_holds_reference_id ON holds (reference_id);
CREATE INDEX idx_holds_expires_at ON holds (expires_at)
    WHERE state = 'ACTIVE' AND expires_at IS NOT NULL;   -- expiry job

-- deposit_addresses
CREATE INDEX idx_deposit_addresses_account_id ON deposit_addresses (account_id);

-- payout_orders
CREATE INDEX idx_payout_orders_account_id ON payout_orders (account_id);
CREATE INDEX idx_payout_orders_hold_id ON payout_orders (hold_id)
    WHERE hold_id IS NOT NULL;
CREATE INDEX idx_payout_orders_tx_hash ON payout_orders (tx_hash)
    WHERE tx_hash IS NOT NULL;
CREATE INDEX idx_payout_orders_open_state ON payout_orders (state)
    WHERE state IN ('REQUESTED', 'HELD', 'SUBMITTED', 'BROADCAST');


INSERT INTO assets (
    code,
    name,
    decimals,
    is_active,
    symbol,
    numeric_code,
    created_on,
    last_updated_on
)
VALUES
    ('USD', 'US Dollar', 2, TRUE, '$', '840', NOW(), NOW()),
    ('NGN', 'Nigerian Naira', 2, TRUE, '₦', '566', NOW(), NOW());