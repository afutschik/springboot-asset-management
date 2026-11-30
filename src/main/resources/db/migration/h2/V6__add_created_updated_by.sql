ALTER TABLE asset
ADD created_by VARCHAR(100);

ALTER TABLE asset
ADD updated_by VARCHAR(100);

ALTER TABLE maintenance
ADD created_by VARCHAR(100);

ALTER TABLE maintenance
ADD updated_by VARCHAR(100);