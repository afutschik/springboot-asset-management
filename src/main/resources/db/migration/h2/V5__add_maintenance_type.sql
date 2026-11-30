ALTER TABLE maintenance
ADD maintenance_type VARCHAR(30);

UPDATE maintenance
SET maintenance_type = 'INSPECTION';

ALTER TABLE maintenance
ALTER COLUMN maintenance_type
SET NOT NULL;