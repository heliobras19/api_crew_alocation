-- Seed completo e destrutivo para TestAngola (PostgreSQL).
-- REQUISITOS:
--   1. Executar a aplicação/migrations antes deste script.
--   2. Usar apenas em desenvolvimento/testes: TODOS os dados funcionais são apagados.
--
-- Regra das escalas 14/14:
--   - alternantes pertencem sempre ao mesmo projecto e exercem o mesmo cargo;
--   - quando um elemento do par entra em WORKING, o outro inicia OFF no mesmo dia;
--   - as viagens de rendição ocorrem no dia anterior ou no próprio dia da troca.
--
-- Login: admin@testangola.local / Teste123!

BEGIN;

TRUNCATE TABLE
    travel_reservation_employees,
    tbl_accomodation_employees,
    tbl_shift_calendar,
    tbl_employee,
    tbl_travel_reservation,
    tbl_accomodations,
    tbl_projects,
    tbl_paid_times,
    tbl_work_status_code,
    tbl_position,
    tbl_address,
    work_area_facility_platform,
    tbl_client_departments,
    tbl_client,
    tbl_company_details,
    tbl_users
RESTART IDENTITY CASCADE;

INSERT INTO tbl_users (full_name, email, password, role) VALUES
    ('Administrador do Sistema', 'admin@testangola.local',
     '$2y$10$r5ZsMhxfyWTInC4LvBmdI.owUtTeoRXkTcqiNhj3VB00BZpE9eaHy', 'ADMIN'),
    ('Coordenador de Operações', 'operacoes@testangola.local',
     '$2y$10$r5ZsMhxfyWTInC4LvBmdI.owUtTeoRXkTcqiNhj3VB00BZpE9eaHy', 'USER');

INSERT INTO tbl_company_details (company_name, company_details) VALUES
    ('Sonadrill Serviços, Lda.', 'Operações e manutenção offshore'),
    ('Kwanza Industrial Services', 'Manutenção mecânica, eléctrica e instrumentação'),
    ('Atlântico Marine Logistics', 'Logística marítima e mobilização de pessoal');

INSERT INTO tbl_client (client_name) VALUES
    ('TotalEnergies Angola'),
    ('Azule Energy'),
    ('Chevron Angola');

INSERT INTO tbl_client_departments (department_name, id_client) VALUES
    ('Produção Offshore', 1),
    ('Manutenção e Integridade', 1),
    ('Operações de Bloco', 2),
    ('Marine Operations', 3);

INSERT INTO work_area_facility_platform (facility_platform_name, id_departament) VALUES
    ('FPSO Girassol', 1),
    ('FPSO Dalia', 2),
    ('Plataforma Kizomba A', 3),
    ('Base do Kwanda - Soyo', 4);

INSERT INTO tbl_position (position_name, position_type) VALUES
    ('Supervisor de Manutenção', 'tech'),
    ('Técnico Mecânico', 'tech'),
    ('Técnico de Instrumentação', 'tech'),
    ('Técnico Electricista', 'tech'),
    ('Operador de Produção', 'tech'),
    ('Coordenador de Logística', 'admin');

INSERT INTO tbl_address (adress, state_province) VALUES
    ('Rua Rainha Ginga, Ingombota', 'Luanda'),
    ('Avenida 21 de Janeiro, Morro Bento', 'Luanda'),
    ('Bairro Popular, Kilamba Kiaxi', 'Luanda'),
    ('Rua Principal do Soyo', 'Zaire'),
    ('Bairro da Luz, Benguela', 'Benguela'),
    ('Zona Industrial de Cabinda', 'Cabinda');

INSERT INTO tbl_paid_times (paid_times) VALUES
    ('Salário Mensal'),
    ('Day Rate Offshore'),
    ('Horas Extra'),
    ('Turno Nocturno');

INSERT INTO tbl_work_status_code (work_status_name, description) VALUES
    ('WORKING', 'Em turno no projecto'),
    ('OFF', 'Folga da rotação'),
    ('TRAVEL', 'Em mobilização ou desmobilização'),
    ('LEAVE', 'Férias ou licença'),
    ('TRAINING', 'Em formação'),
    ('STANDBY', 'Disponível para mobilização');

INSERT INTO tbl_projects
    (project_name, work_order, charge_code_afe_cost_center, start_date, end_date, id_facility_platform)
VALUES
    ('Manutenção Integrada FPSO Girassol', 'WO-GIR-2026-041', 'AFE-GIR-MNT-26',
     DATE '2026-10-01', DATE '2027-03-31', 1),
    ('Campanha de Integridade FPSO Dalia', 'WO-DAL-2026-018', 'CC-DAL-INT-26',
     DATE '2026-10-15', DATE '2027-02-28', 2),
    ('Operação e Fiabilidade Kizomba A', 'WO-KZA-2026-077', 'AFE-KZA-OPS-26',
     DATE '2026-09-01', DATE '2027-06-30', 3);

-- Seis pares de alternantes. Cada par partilha projecto, departamento e cargo.
INSERT INTO tbl_employee
    (full_name, gender, birth_day, employee_type, hire_date, status, dawinci,
     id_employee_alternant, email_address, phone_number, id_company, nationality,
     residence, id_address, id_position, id_departament, id_travel_reservation,
     project_id, id_paid_time)
VALUES
    ('António Manuel', 'M', DATE '1986-03-12', 'Permanent', DATE '2017-02-01', 'Active',
     'DW-21001', 2, 'antonio.manuel@sonadrill.test', '+244 923 210 001', 1, 'Angolana',
     'Luanda', 1, 1, 2, NULL, 1, 1),
    ('Mateus Simão', 'M', DATE '1988-01-21', 'Permanent', DATE '2018-06-14', 'Active',
     'DW-21002', 1, 'mateus.simao@sonadrill.test', '+244 923 210 002', 1, 'Angolana',
     'Luanda', 2, 1, 2, NULL, 1, 1),

    ('Bento Joaquim', 'M', DATE '1989-11-02', 'Contractor', DATE '2022-01-15', 'Active',
     'DW-21003', 4, 'bento.joaquim@kwanza.test', '+244 923 210 003', 2, 'Angolana',
     'Cabinda', 6, 2, 2, NULL, 1, 2),
    ('Osvaldo Cambuta', 'M', DATE '1985-07-07', 'Contractor', DATE '2021-09-17', 'Active',
     'DW-21004', 3, 'osvaldo.cambuta@kwanza.test', '+244 923 210 004', 2, 'Angolana',
     'Benguela', 5, 2, 2, NULL, 1, 2),

    ('Edna Francisco', 'F', DATE '1992-04-15', 'Permanent', DATE '2020-03-10', 'Active',
     'DW-21005', 6, 'edna.francisco@sonadrill.test', '+244 923 210 005', 1, 'Angolana',
     'Luanda', 3, 3, 2, NULL, 2, 1),
    ('Rosa Chissola', 'F', DATE '1990-09-23', 'Permanent', DATE '2019-12-09', 'Active',
     'DW-21006', 5, 'rosa.chissola@sonadrill.test', '+244 923 210 006', 1, 'Angolana',
     'Luanda', 1, 3, 2, NULL, 2, 1),

    ('Carla Mendes', 'F', DATE '1994-01-19', 'Contractor', DATE '2023-06-01', 'Active',
     'DW-21007', 8, 'carla.mendes@kwanza.test', '+244 923 210 007', 2, 'Angolana',
     'Luanda', 2, 4, 2, NULL, 2, 2),
    ('Patrícia Neto', 'F', DATE '1993-11-14', 'Contractor', DATE '2022-02-02', 'Active',
     'DW-21008', 7, 'patricia.neto@kwanza.test', '+244 923 210 008', 2, 'Angolana',
     'Luanda', 3, 4, 2, NULL, 2, 2),

    ('Daniel Cassoma', 'M', DATE '1983-09-08', 'Permanent', DATE '2016-08-21', 'Active',
     'DW-21009', 10, 'daniel.cassoma@sonadrill.test', '+244 923 210 009', 1, 'Angolana',
     'Soyo', 4, 5, 3, NULL, 3, 1),
    ('Quim Alberto', 'M', DATE '1982-04-09', 'Permanent', DATE '2014-03-25', 'Active',
     'DW-21010', 9, 'quim.alberto@sonadrill.test', '+244 923 210 010', 1, 'Angolana',
     'Soyo', 4, 5, 3, NULL, 3, 1),

    ('Isabel Paca', 'F', DATE '1989-10-11', 'Permanent', DATE '2018-07-22', 'Active',
     'DW-21011', 12, 'isabel.paca@atlantico.test', '+244 923 210 011', 3, 'Angolana',
     'Luanda', 1, 6, 3, NULL, 3, 1),
    ('Yara Bernardo', 'F', DATE '1992-01-08', 'Permanent', DATE '2020-09-13', 'Active',
     'DW-21012', 11, 'yara.bernardo@atlantico.test', '+244 923 210 012', 3, 'Angolana',
     'Luanda', 2, 6, 3, NULL, 3, 1);

INSERT INTO tbl_accomodations (accomodation_name) VALUES
    ('Alojamento FPSO Girassol'),
    ('Alojamento FPSO Dalia'),
    ('Alojamento Kizomba A'),
    ('Hotel de Trânsito Luanda'),
    ('Campo Kwanda - Soyo');

INSERT INTO tbl_accomodation_employees (id_accomodation, id_employee) VALUES
    (1, 1), (1, 2), (1, 3), (1, 4),
    (2, 5), (2, 6), (2, 7), (2, 8),
    (3, 9), (3, 10), (3, 11), (3, 12);

-- Viagens de rendição. route_type/date são mantidos por compatibilidade legada.
INSERT INTO tbl_travel_reservation
    (route_type, date, trip_type, origin, destination, departure_date_time,
     arrival_date_time, transport_type, reference_number, status, notes,
     project_id, created_at, updated_at)
VALUES
    ('IN', DATE '2026-11-01', 'OUTBOUND', 'Luanda', 'FPSO Girassol',
     TIMESTAMPTZ '2026-11-01 07:00:00+01', TIMESTAMPTZ '2026-11-01 09:00:00+01',
     'FLIGHT', 'DT-601', 'COMPLETED', 'Mobilização da equipa A', 1, now(), now()),
    ('OUT', DATE '2026-11-15', 'RETURN', 'FPSO Girassol', 'Luanda',
     TIMESTAMPTZ '2026-11-15 10:30:00+01', TIMESTAMPTZ '2026-11-15 12:30:00+01',
     'FLIGHT', 'DT-614', 'CONFIRMED', 'Desmobilização da equipa A', 1, now(), now()),
    ('IN', DATE '2026-11-15', 'OUTBOUND', 'Luanda', 'FPSO Girassol',
     TIMESTAMPTZ '2026-11-15 07:00:00+01', TIMESTAMPTZ '2026-11-15 09:00:00+01',
     'FLIGHT', 'DT-613', 'CONFIRMED', 'Mobilização da equipa B', 1, now(), now()),
    ('OUT', DATE '2026-11-29', 'RETURN', 'FPSO Girassol', 'Luanda',
     TIMESTAMPTZ '2026-11-29 10:30:00+01', TIMESTAMPTZ '2026-11-29 12:30:00+01',
     'FLIGHT', 'DT-628', 'PLANNED', 'Próxima desmobilização da equipa B', 1, now(), now()),

    ('IN', DATE '2026-11-05', 'OUTBOUND', 'Luanda', 'FPSO Dalia',
     TIMESTAMPTZ '2026-11-05 06:40:00+01', TIMESTAMPTZ '2026-11-05 08:35:00+01',
     'FLIGHT', 'DT-705', 'COMPLETED', 'Mobilização da equipa A', 2, now(), now()),
    ('OUT', DATE '2026-11-19', 'RETURN', 'FPSO Dalia', 'Luanda',
     TIMESTAMPTZ '2026-11-19 11:00:00+01', TIMESTAMPTZ '2026-11-19 12:55:00+01',
     'FLIGHT', 'DT-718', 'CONFIRMED', 'Desmobilização da equipa A', 2, now(), now()),
    ('IN', DATE '2026-11-19', 'OUTBOUND', 'Luanda', 'FPSO Dalia',
     TIMESTAMPTZ '2026-11-19 06:40:00+01', TIMESTAMPTZ '2026-11-19 08:35:00+01',
     'FLIGHT', 'DT-717', 'CONFIRMED', 'Mobilização da equipa B', 2, now(), now()),
    ('OUT', DATE '2026-12-03', 'RETURN', 'FPSO Dalia', 'Luanda',
     TIMESTAMPTZ '2026-12-03 11:00:00+01', TIMESTAMPTZ '2026-12-03 12:55:00+01',
     'FLIGHT', 'DT-732', 'PLANNED', 'Próxima desmobilização da equipa B', 2, now(), now()),

    ('IN', DATE '2026-11-09', 'OUTBOUND', 'Luanda', 'Soyo',
     TIMESTAMPTZ '2026-11-09 08:30:00+01', TIMESTAMPTZ '2026-11-09 09:45:00+01',
     'FLIGHT', 'DT-809', 'COMPLETED', 'Ligação para Kizomba A', 3, now(), now()),
    ('OUT', DATE '2026-11-23', 'RETURN', 'Soyo', 'Luanda',
     TIMESTAMPTZ '2026-11-23 16:00:00+01', TIMESTAMPTZ '2026-11-23 17:15:00+01',
     'FLIGHT', 'DT-822', 'CONFIRMED', 'Desmobilização da equipa A', 3, now(), now()),
    ('IN', DATE '2026-11-23', 'OUTBOUND', 'Luanda', 'Soyo',
     TIMESTAMPTZ '2026-11-23 08:30:00+01', TIMESTAMPTZ '2026-11-23 09:45:00+01',
     'FLIGHT', 'DT-821', 'CONFIRMED', 'Mobilização da equipa B', 3, now(), now()),
    ('OUT', DATE '2026-12-07', 'RETURN', 'Soyo', 'Luanda',
     TIMESTAMPTZ '2026-12-07 16:00:00+01', TIMESTAMPTZ '2026-12-07 17:15:00+01',
     'FLIGHT', 'DT-836', 'PLANNED', 'Próxima desmobilização da equipa B', 3, now(), now());

-- Passageiros: cada viagem transporta a metade correspondente de cada projecto.
INSERT INTO travel_reservation_employees (travel_reservation_id, employee_id) VALUES
    (1, 1), (1, 3), (2, 1), (2, 3), (3, 2), (3, 4), (4, 2), (4, 4),
    (5, 5), (5, 7), (6, 5), (6, 7), (7, 6), (7, 8), (8, 6), (8, 8),
    (9, 9), (9, 11), (10, 9), (10, 11), (11, 10), (11, 12), (12, 10), (12, 12);

-- Escalas 14/14. Em cada data de rendição, A passa a OFF e B passa a WORKING.
INSERT INTO tbl_shift_calendar
    (start_day, end_day, employee_id, travel_reservation, work_status_id)
VALUES
    -- Projecto 1, rendições em 15 e 29 de Novembro
    (DATE '2026-11-01', DATE '2026-11-14', 1, NULL, 1),
    (DATE '2026-11-15', DATE '2026-11-28', 1, 2, 2),
    (DATE '2026-11-29', DATE '2026-12-12', 1, NULL, 1),
    (DATE '2026-11-01', DATE '2026-11-14', 2, NULL, 2),
    (DATE '2026-11-15', DATE '2026-11-28', 2, 3, 1),
    (DATE '2026-11-29', DATE '2026-12-12', 2, 4, 2),
    (DATE '2026-11-01', DATE '2026-11-14', 3, NULL, 1),
    (DATE '2026-11-15', DATE '2026-11-28', 3, 2, 2),
    (DATE '2026-11-29', DATE '2026-12-12', 3, NULL, 1),
    (DATE '2026-11-01', DATE '2026-11-14', 4, NULL, 2),
    (DATE '2026-11-15', DATE '2026-11-28', 4, 3, 1),
    (DATE '2026-11-29', DATE '2026-12-12', 4, 4, 2),

    -- Projecto 2, rendições em 19 de Novembro e 3 de Dezembro
    (DATE '2026-11-05', DATE '2026-11-18', 5, NULL, 1),
    (DATE '2026-11-19', DATE '2026-12-02', 5, 6, 2),
    (DATE '2026-12-03', DATE '2026-12-16', 5, NULL, 1),
    (DATE '2026-11-05', DATE '2026-11-18', 6, NULL, 2),
    (DATE '2026-11-19', DATE '2026-12-02', 6, 7, 1),
    (DATE '2026-12-03', DATE '2026-12-16', 6, 8, 2),
    (DATE '2026-11-05', DATE '2026-11-18', 7, NULL, 1),
    (DATE '2026-11-19', DATE '2026-12-02', 7, 6, 2),
    (DATE '2026-12-03', DATE '2026-12-16', 7, NULL, 1),
    (DATE '2026-11-05', DATE '2026-11-18', 8, NULL, 2),
    (DATE '2026-11-19', DATE '2026-12-02', 8, 7, 1),
    (DATE '2026-12-03', DATE '2026-12-16', 8, 8, 2),

    -- Projecto 3, rendições em 23 de Novembro e 7 de Dezembro
    (DATE '2026-11-09', DATE '2026-11-22', 9, NULL, 1),
    (DATE '2026-11-23', DATE '2026-12-06', 9, 10, 2),
    (DATE '2026-12-07', DATE '2026-12-20', 9, NULL, 1),
    (DATE '2026-11-09', DATE '2026-11-22', 10, NULL, 2),
    (DATE '2026-11-23', DATE '2026-12-06', 10, 11, 1),
    (DATE '2026-12-07', DATE '2026-12-20', 10, 12, 2),
    (DATE '2026-11-09', DATE '2026-11-22', 11, NULL, 1),
    (DATE '2026-11-23', DATE '2026-12-06', 11, 10, 2),
    (DATE '2026-12-07', DATE '2026-12-20', 11, NULL, 1),
    (DATE '2026-11-09', DATE '2026-11-22', 12, NULL, 2),
    (DATE '2026-11-23', DATE '2026-12-06', 12, 11, 1),
    (DATE '2026-12-07', DATE '2026-12-20', 12, 12, 2);

-- Guardas de integridade do próprio seed. Qualquer inconsistência cancela a transacção.
DO $$
BEGIN
    IF EXISTS (
        SELECT 1
        FROM tbl_employee employee
        LEFT JOIN tbl_employee alternant
            ON alternant.id_employee = employee.id_employee_alternant
        WHERE alternant.id_employee IS NULL
           OR alternant.project_id IS DISTINCT FROM employee.project_id
           OR alternant.id_employee_alternant IS DISTINCT FROM employee.id_employee
    ) THEN
        RAISE EXCEPTION 'Seed inválido: alternantes inexistentes, assimétricos ou em projectos diferentes';
    END IF;

    IF EXISTS (
        SELECT 1
        FROM tbl_employee employee
        JOIN tbl_employee alternant
            ON alternant.id_employee = employee.id_employee_alternant
           AND employee.id_employee < alternant.id_employee
        JOIN tbl_shift_calendar employee_shift
            ON employee_shift.employee_id = employee.id_employee
           AND employee_shift.work_status_id = 1
        JOIN tbl_shift_calendar alternant_shift
            ON alternant_shift.employee_id = alternant.id_employee
           AND alternant_shift.work_status_id = 1
        WHERE daterange(employee_shift.start_day, employee_shift.end_day, '[]')
              && daterange(alternant_shift.start_day, alternant_shift.end_day, '[]')
    ) THEN
        RAISE EXCEPTION 'Seed inválido: existem alternantes simultaneamente em WORKING';
    END IF;
END $$;

COMMIT;

-- Verificações úteis após executar o seed:
-- SELECT e.id_employee, e.full_name, e.id_employee_alternant, e.project_id,
--        a.full_name AS alternante, a.project_id AS projecto_alternante
-- FROM tbl_employee e JOIN tbl_employee a ON a.id_employee = e.id_employee_alternant
-- ORDER BY e.id_employee;
--
-- Resultado esperado: 2 utilizadores, 3 projectos, 12 colaboradores (6 pares),
-- 12 viagens, 24 relações viagem/passageiro e 36 períodos de escala.
