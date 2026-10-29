-- Migração compatível: mantém route_type/date e importa a antiga relação Employee -> TravelReservation.
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS trip_type varchar(20);
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS origin varchar(255);
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS destination varchar(255);
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS departure_date_time timestamptz;
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS arrival_date_time timestamptz;
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS transport_type varchar(20);
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS reference_number varchar(255);
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS status varchar(20);
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS notes text;
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS project_id bigint;
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS created_at timestamptz;
ALTER TABLE tbl_travel_reservation ADD COLUMN IF NOT EXISTS updated_at timestamptz;

UPDATE tbl_travel_reservation
SET trip_type = CASE
        WHEN upper(coalesce(route_type, '')) IN ('IN', 'RETURN', 'RETORNO') THEN 'RETURN'
        WHEN upper(coalesce(route_type, '')) IN ('TRANSFER', 'TRANSFERENCIA', 'TRANSFERÊNCIA') THEN 'TRANSFER'
        ELSE 'OUTBOUND' END,
    origin = coalesce(nullif(origin, ''), 'LEGACY_ORIGIN'),
    destination = coalesce(nullif(destination, ''), 'LEGACY_DESTINATION'),
    departure_date_time = coalesce(departure_date_time, date::timestamp AT TIME ZONE 'Africa/Luanda', now()),
    transport_type = coalesce(transport_type, 'OTHER'),
    status = coalesce(status, 'PLANNED'),
    created_at = coalesce(created_at, now()),
    updated_at = coalesce(updated_at, now())
WHERE trip_type IS NULL OR origin IS NULL OR destination IS NULL OR departure_date_time IS NULL
   OR transport_type IS NULL OR status IS NULL OR created_at IS NULL OR updated_at IS NULL;

ALTER TABLE tbl_travel_reservation ALTER COLUMN trip_type SET NOT NULL;
ALTER TABLE tbl_travel_reservation ALTER COLUMN origin SET NOT NULL;
ALTER TABLE tbl_travel_reservation ALTER COLUMN destination SET NOT NULL;
ALTER TABLE tbl_travel_reservation ALTER COLUMN departure_date_time SET NOT NULL;
ALTER TABLE tbl_travel_reservation ALTER COLUMN transport_type SET NOT NULL;
ALTER TABLE tbl_travel_reservation ALTER COLUMN status SET NOT NULL;
ALTER TABLE tbl_travel_reservation ALTER COLUMN created_at SET NOT NULL;
ALTER TABLE tbl_travel_reservation ALTER COLUMN updated_at SET NOT NULL;

DO $$ BEGIN
    ALTER TABLE tbl_travel_reservation ADD CONSTRAINT fk_travel_project
        FOREIGN KEY (project_id) REFERENCES tbl_projects(project_id);
EXCEPTION WHEN duplicate_object THEN NULL; END $$;

CREATE TABLE IF NOT EXISTS travel_reservation_employees (
    travel_reservation_id bigint NOT NULL,
    employee_id bigint NOT NULL,
    CONSTRAINT fk_tre_travel FOREIGN KEY (travel_reservation_id)
        REFERENCES tbl_travel_reservation(id_travel_reservation) ON DELETE CASCADE,
    CONSTRAINT fk_tre_employee FOREIGN KEY (employee_id)
        REFERENCES tbl_employee(id_employee),
    CONSTRAINT uk_travel_employee UNIQUE (travel_reservation_id, employee_id)
);

INSERT INTO travel_reservation_employees (travel_reservation_id, employee_id)
SELECT id_travel_reservation, id_employee
FROM tbl_employee
WHERE id_travel_reservation IS NOT NULL
ON CONFLICT (travel_reservation_id, employee_id) DO NOTHING;

CREATE INDEX IF NOT EXISTS idx_travel_departure ON tbl_travel_reservation(departure_date_time);
CREATE INDEX IF NOT EXISTS idx_travel_project ON tbl_travel_reservation(project_id);
CREATE INDEX IF NOT EXISTS idx_tre_employee ON travel_reservation_employees(employee_id);
