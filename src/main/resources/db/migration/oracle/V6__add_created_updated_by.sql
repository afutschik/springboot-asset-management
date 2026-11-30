ALTER TABLE asset
ADD (
    created_by VARCHAR2(100),
    updated_by VARCHAR2(100)
);

ALTER TABLE maintenance
ADD (
    created_by VARCHAR2(100),
    updated_by VARCHAR2(100)
);