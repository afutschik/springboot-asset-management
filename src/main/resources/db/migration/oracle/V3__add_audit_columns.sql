ALTER TABLE asset
ADD (
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

ALTER TABLE maintenance
ADD (
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);