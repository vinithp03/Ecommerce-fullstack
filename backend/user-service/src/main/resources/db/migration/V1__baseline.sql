
-- 1. Account status enum
CREATE TYPE account_status AS ENUM (
    'ACTIVE',
    'PENDING',
    'DISABLED',
    'BLOCKED',
    'DEACTIVATED',
    'DELETED'
);

-- 2. Users table
CREATE TABLE users (
                       user_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

                       user_email VARCHAR(255) NOT NULL UNIQUE,

                       password_hash VARCHAR(255) NOT NULL,

                       joined_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

                       account_status account_status NOT NULL DEFAULT 'PENDING',

                       deletion_requested_at TIMESTAMPTZ,

                       deleted_at TIMESTAMPTZ,

                       CONSTRAINT chk_deletion_timestamps
                           CHECK (
                               (
                                   account_status = 'DEACTIVATED'
                                       AND deletion_requested_at IS NOT NULL
                                       AND deleted_at IS NULL
                                   )
                                   OR
                               (
                                   account_status = 'DELETED'
                                       AND deletion_requested_at IS NOT NULL
                                       AND deleted_at IS NOT NULL
                                   )
                                   OR
                               (
                                   account_status NOT IN ('DEACTIVATED', 'DELETED')
                                       AND deletion_requested_at IS NULL
                                       AND deleted_at IS NULL
                                   )
                               )
);

