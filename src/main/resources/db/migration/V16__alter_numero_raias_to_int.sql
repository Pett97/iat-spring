UPDATE armas
SET numero_raias = '0'
WHERE numero_raias IS NULL
   OR TRIM(numero_raias) = ''
   OR numero_raias NOT REGEXP '^[0-9]+$';

ALTER TABLE armas
MODIFY COLUMN numero_raias INT NOT NULL DEFAULT 0;
