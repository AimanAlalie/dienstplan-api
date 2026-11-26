CREATE TABLE shift_types
(
    id            UUID PRIMARY KEY     DEFAULT gen_random_uuid(),
    name          TEXT        NOT NULL,
    abbreviation  TEXT        NOT NULL UNIQUE,
    default_start TIME        NOT NULL,
    default_end   TIME        NOT NULL,
    color         TEXT        NOT NULL DEFAULT '#3b82f6',
    is_active     BOOLEAN     NOT NULL DEFAULT true,
    sort_order    SMALLINT    NOT NULL DEFAULT 0,
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT chk_shift_types_start_not_end CHECK (default_start <> default_end)
);

CREATE INDEX idx_shift_types_is_active ON shift_types (is_active);