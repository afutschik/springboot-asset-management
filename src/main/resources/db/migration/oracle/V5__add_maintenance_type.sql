ALTER TABLE maintenance
ADD maintenance_type VARCHAR2(30);

UPDATE maintenance
SET maintenance_type = 'INSPECTION';

ALTER TABLE maintenance
MODIFY maintenance_type NOT NULL;