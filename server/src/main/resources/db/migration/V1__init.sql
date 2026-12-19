CREATE TABLE users (
    id              UUID PRIMARY KEY,
    region          CHAR(2),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    last_seen_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE devices (
    id              UUID PRIMARY KEY,
    user_id         UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    device_id       TEXT NOT NULL UNIQUE,
    secret_hash     TEXT NOT NULL,
    platform        TEXT NOT NULL CHECK (platform IN ('android', 'ios')),
    app_version     TEXT,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_devices_user_id ON devices(user_id);