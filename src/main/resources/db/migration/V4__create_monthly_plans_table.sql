
CREATE TABLE monthly_plans (
                               id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

                               year SMALLINT NOT NULL,
                               month SMALLINT NOT NULL,

                               status TEXT NOT NULL DEFAULT 'DRAFT',

                               notes TEXT,

                               published_at TIMESTAMPTZ,

                               created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                               updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

                               CONSTRAINT chk_monthly_plans_year
                                   CHECK (year >= 2026 AND year <= 2100),

    CONSTRAINT chk_monthly_plans_month
        CHECK (month >= 1 AND month <= 12),

    CONSTRAINT chk_monthly_plans_status
        CHECK (status IN ('DRAFT', 'REVIEW', 'PUBLISHED', 'ARCHIVED')),

    CONSTRAINT uq_monthly_plans_year_month
        UNIQUE (year, month)
);
