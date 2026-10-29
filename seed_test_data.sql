-- Dados de teste para TestAngola (PostgreSQL)
--
-- Pre-requisito: iniciar a API pelo menos uma vez para o Hibernate criar as tabelas.
-- O script nao apaga dados existentes e pode ser executado novamente.
-- Os IDs 900001+ ficam reservados aos dados deste seed.
--
-- Utilizadores para login:
--   admin@testangola.local / Teste123!
--   user@testangola.local  / Teste123!

BEGIN;

-- Utilizadores (senha BCrypt: Teste123!)
INSERT INTO tbl_users (id_user, full_name, email, password, role) VALUES
    (900001, 'Administrador de Teste', 'admin@testangola.local', '$2y$10$r5ZsMhxfyWTInC4LvBmdI.owUtTeoRXkTcqiNhj3VB00BZpE9eaHy', 'ADMIN'),
    (900002, 'Utilizador de Teste',   'user@testangola.local',  '$2y$10$r5ZsMhxfyWTInC4LvBmdI.owUtTeoRXkTcqiNhj3VB00BZpE9eaHy', 'USER')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_company_details (id_company, company_name, company_details) VALUES
    (900001, 'TestAngola Services', 'Operadora e prestadora de servicos de workforce'),
    (900002, 'Kwanza Manutencao',   'Manutencao industrial e apoio offshore'),
    (900003, 'Atlantico Logistics', 'Logistica, viagens e mobilizacao de equipas')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_client (id_client, client_name) VALUES
    (900001, 'Sonangol'),
    (900002, 'Azule Energy'),
    (900003, 'TotalEnergies Angola'),
    (900004, 'Chevron Angola')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_client_departments (id_departamento, department_name, id_client) VALUES
    (900001, 'Operacoes',             900001),
    (900002, 'Manutencao',            900001),
    (900003, 'Drilling',              900002),
    (900004, 'HSE',                   900002),
    (900005, 'Producao',              900003),
    (900006, 'Projetos e Engenharia', 900003),
    (900007, 'Logistica',             900004),
    (900008, 'Marine Operations',     900004)
ON CONFLICT DO NOTHING;

INSERT INTO work_area_facility_platform (id, facility_platform_name, id_departament) VALUES
    (900001, 'FPSO Girassol',          900005),
    (900002, 'FPSO Dalia',             900005),
    (900003, 'Plataforma Kizomba A',   900001),
    (900004, 'Plataforma Kizomba B',   900002),
    (900005, 'Bloco 18 - Greater Plutonio', 900003),
    (900006, 'Base do Kwanda - Soyo',  900007),
    (900007, 'Terminal do Malongo',    900008),
    (900008, 'Base Operacional Luanda',900006)
ON CONFLICT DO NOTHING;

INSERT INTO tbl_position (id_position_code, position_name, position_type) VALUES
    (900001, 'Project Manager',          'admin'),
    (900002, 'HSE Supervisor',           'tech'),
    (900003, 'Mechanical Technician',    'tech'),
    (900004, 'Electrical Technician',    'tech'),
    (900005, 'Instrument Technician',    'tech'),
    (900006, 'Rigger',                   'tech'),
    (900007, 'Scaffolder',               'tech'),
    (900008, 'Welder',                   'tech'),
    (900009, 'Crane Operator',           'tech'),
    (900010, 'Logistics Coordinator',    'admin'),
    (900011, 'Planning Engineer',        'admin'),
    (900012, 'QA/QC Inspector',          'tech')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_address (id_address, adress, state_province) VALUES
    (900001, 'Rua Rainha Ginga, Ingombota',       'Luanda'),
    (900002, 'Avenida Pedro de Castro Van-Dunem', 'Luanda'),
    (900003, 'Bairro Popular, Kilamba Kiaxi',      'Luanda'),
    (900004, 'Rua Principal do Soyo',              'Zaire'),
    (900005, 'Zona Industrial de Cabinda',         'Cabinda'),
    (900006, 'Bairro da Luz, Benguela',            'Benguela'),
    (900007, 'Centralidade do Lubango',            'Huila'),
    (900008, 'Centro da Cidade do Huambo',         'Huambo')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_paid_times (id_paid_time, paid_times) VALUES
    (900001, 'Regular'),
    (900002, 'Overtime'),
    (900003, 'Day Rate'),
    (900004, 'Night Shift'),
    (900005, 'Weekend/Holiday'),
    (900006, 'Unpaid Leave')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_work_status_code (work_status_id, work_status_name, description) VALUES
    (900001, 'WORKING',    'Em turno ou em actividade no local'),
    (900002, 'OFF',        'Folga programada'),
    (900003, 'TRAVEL',     'Em viagem de mobilizacao ou desmobilizacao'),
    (900004, 'LEAVE',      'Ferias ou licenca aprovada'),
    (900005, 'SICK',       'Ausencia por motivo de saude'),
    (900006, 'TRAINING',   'Em formacao'),
    (900007, 'STANDBY',    'Disponivel em regime de standby')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_travel_reservation (id_travel_reservation, route_type, date) VALUES
    (900001, 'IN',  DATE '2026-10-26'),
    (900002, 'OUT', DATE '2026-11-09'),
    (900003, 'IN',  DATE '2026-10-28'),
    (900004, 'OUT', DATE '2026-11-11'),
    (900005, 'IN',  DATE '2026-11-02'),
    (900006, 'OUT', DATE '2026-11-16'),
    (900007, 'IN',  DATE '2026-11-05'),
    (900008, 'OUT', DATE '2026-11-19'),
    (900009, 'IN',  DATE '2026-11-09'),
    (900010, 'OUT', DATE '2026-11-23'),
    (900011, 'IN',  DATE '2026-11-12'),
    (900012, 'OUT', DATE '2026-11-26')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_projects
    (project_id, project_name, work_order, charge_code_afe_cost_center, start_date, end_date, id_facility_platform)
VALUES
    (900001, 'Paragem Geral Girassol',       'WO-2026-1001', 'AFE-GIR-26-01', DATE '2026-10-01', DATE '2026-12-20', 900001),
    (900002, 'Manutencao Preventiva Dalia',  'WO-2026-1002', 'CC-DAL-MNT-08', DATE '2026-10-15', DATE '2027-01-15', 900002),
    (900003, 'Upgrade Electrico Kizomba A',  'WO-2026-1003', 'AFE-KZA-EL-14', DATE '2026-09-01', DATE '2026-11-30', 900003),
    (900004, 'Inspeccao Estrutural Kizomba B','WO-2026-1004','CC-KZB-QC-07', DATE '2026-11-01', DATE '2026-12-15', 900004),
    (900005, 'Campanha HSE Bloco 18',        'WO-2026-1005', 'HSE-B18-2026',  DATE '2026-10-20', DATE '2026-11-20', 900005),
    (900006, 'Mobilizacao Base Kwanda',      'WO-2026-1006', 'LOG-SOY-26-11', DATE '2026-11-01', DATE '2027-02-28', 900006),
    (900007, 'Reabilitacao Terminal Malongo','WO-2026-1007', 'AFE-MAL-26-03', DATE '2026-08-15', DATE '2027-03-31', 900007),
    (900008, 'Planeamento Workforce 2027',   'WO-2026-1008', 'ADM-LAD-2027',  DATE '2026-10-01', DATE '2026-12-31', 900008)
ON CONFLICT DO NOTHING;

-- Funcionarios com combinacoes variadas de empresa, cliente, cargo, projecto e estado.
INSERT INTO tbl_employee
    (id_employee, full_name, gender, birth_day, employee_type, hire_date, status,
     dawinci, id_employee_alternant, email_address, phone_number, id_company,
     nationality, residence, id_address, id_position, id_departament,
     id_travel_reservation, project_id, id_paid_time)
VALUES
    (900001, 'Agostinho Manuel',     'M', DATE '1985-03-12', 'Permanent', DATE '2018-02-01', 'Active',   'DW-10001', 900013, 'agostinho.manuel@example.test', '+244923000001', 900001, 'Angolana',   'Luanda',   900001, 900001, 900006, 900001, 900008, 900001),
    (900002, 'Ana Paula Domingos',   'F', DATE '1990-07-24', 'Permanent', DATE '2020-05-18', 'Active',   'DW-10002', 900014, 'ana.domingos@example.test',     '+244923000002', 900001, 'Angolana',   'Luanda',   900002, 900011, 900006, 900003, 900008, 900001),
    (900003, 'Bento Joaquim',        'M', DATE '1988-11-02', 'Contractor',DATE '2024-01-15', 'Active',   'DW-10003', 900015, 'bento.joaquim@example.test',    '+244923000003', 900002, 'Angolana',   'Cabinda',  900005, 900003, 900005, 900001, 900001, 900002),
    (900004, 'Carla Mendes',         'F', DATE '1994-01-19', 'Contractor',DATE '2025-06-01', 'Active',   'DW-10004', 900016, 'carla.mendes@example.test',     '+244923000004', 900002, 'Angolana',   'Luanda',   900003, 900004, 900005, 900003, 900001, 900004),
    (900005, 'Daniel Cassoma',       'M', DATE '1983-09-08', 'Permanent', DATE '2017-08-21', 'Active',   'DW-10005', 900017, 'daniel.cassoma@example.test',   '+244923000005', 900001, 'Angolana',   'Soyo',     900004, 900005, 900003, 900005, 900005, 900001),
    (900006, 'Edna Francisco',       'F', DATE '1992-04-15', 'Permanent', DATE '2021-03-10', 'Active',   'DW-10006', 900018, 'edna.francisco@example.test',   '+244923000006', 900001, 'Angolana',   'Luanda',   900001, 900002, 900004, 900005, 900005, 900003),
    (900007, 'Fernando Miguel',      'M', DATE '1987-06-30', 'Contractor',DATE '2023-09-01', 'Active',   'DW-10007', 900019, 'fernando.miguel@example.test',   '+244923000007', 900002, 'Angolana',   'Benguela', 900006, 900006, 900001, 900007, 900003, 900002),
    (900008, 'Graça António',        'F', DATE '1996-12-05', 'Contractor',DATE '2025-02-12', 'Active',   'DW-10008', 900020, 'graca.antonio@example.test',     '+244923000008', 900002, 'Angolana',   'Luanda',   900002, 900007, 900001, 900007, 900003, 900005),
    (900009, 'Hélder Mateus',        'M', DATE '1981-02-27', 'Permanent', DATE '2015-11-03', 'Active',   'DW-10009', 900021, 'helder.mateus@example.test',     '+244923000009', 900001, 'Angolana',   'Cabinda',  900005, 900008, 900002, 900009, 900007, 900002),
    (900010, 'Isabel Paca',          'F', DATE '1989-10-11', 'Permanent', DATE '2019-07-22', 'Active',   'DW-10010', 900022, 'isabel.paca@example.test',       '+244923000010', 900003, 'Angolana',   'Luanda',   900003, 900010, 900007, 900009, 900006, 900001),
    (900011, 'João Quiala',          'M', DATE '1993-05-04', 'Contractor',DATE '2024-04-08', 'Active',   'DW-10011', 900023, 'joao.quiala@example.test',       '+244923000011', 900003, 'Angolana',   'Soyo',     900004, 900009, 900008, 900011, 900007, 900004),
    (900012, 'Luzia Cardoso',        'F', DATE '1991-08-18', 'Permanent', DATE '2020-10-05', 'Active',   'DW-10012', 900024, 'luzia.cardoso@example.test',     '+244923000012', 900001, 'Angolana',   'Luanda',   900001, 900012, 900002, 900011, 900004, 900001),
    (900013, 'Mateus Simão',         'M', DATE '1986-01-21', 'Permanent', DATE '2016-06-14', 'Active',   'DW-10013', 900001, 'mateus.simao@example.test',      '+244923000013', 900001, 'Angolana',   'Luanda',   900002, 900001, 900006, 900002, 900008, 900001),
    (900014, 'Nádia Lopes',          'F', DATE '1995-03-29', 'Contractor',DATE '2025-01-06', 'Active',   'DW-10014', 900002, 'nadia.lopes@example.test',       '+244923000014', 900003, 'Angolana',   'Benguela', 900006, 900011, 900006, 900004, 900008, 900003),
    (900015, 'Osvaldo Cambuta',      'M', DATE '1984-07-07', 'Permanent', DATE '2018-09-17', 'Active',   'DW-10015', 900003, 'osvaldo.cambuta@example.test',   '+244923000015', 900002, 'Angolana',   'Cabinda',  900005, 900003, 900005, 900006, 900002, 900002),
    (900016, 'Patrícia Neto',        'F', DATE '1997-11-14', 'Contractor',DATE '2026-02-02', 'Active',   'DW-10016', 900004, 'patricia.neto@example.test',     '+244923000016', 900002, 'Angolana',   'Luanda',   900003, 900004, 900005, 900006, 900002, 900004),
    (900017, 'Quim Alberto',         'M', DATE '1982-04-09', 'Permanent', DATE '2014-03-25', 'Active',   'DW-10017', 900005, 'quim.alberto@example.test',      '+244923000017', 900001, 'Angolana',   'Soyo',     900004, 900005, 900003, 900008, 900005, 900001),
    (900018, 'Rosa Chissola',        'F', DATE '1990-09-23', 'Permanent', DATE '2019-12-09', 'On Leave', 'DW-10018', 900006, 'rosa.chissola@example.test',    '+244923000018', 900001, 'Angolana',   'Luanda',   900001, 900002, 900004, NULL,   900005, 900006),
    (900019, 'Sebastião Paulo',      'M', DATE '1988-12-17', 'Contractor',DATE '2023-05-15', 'Active',   'DW-10019', 900007, 'sebastiao.paulo@example.test',   '+244923000019', 900002, 'Angolana',   'Huambo',   900008, 900006, 900001, 900010, 900003, 900002),
    (900020, 'Teresa Faria',         'F', DATE '1993-02-10', 'Contractor',DATE '2024-08-01', 'Active',   'DW-10020', 900008, 'teresa.faria@example.test',      '+244923000020', 900002, 'Angolana',   'Lubango',  900007, 900007, 900001, 900010, 900003, 900005),
    (900021, 'Urbano José',          'M', DATE '1979-06-06', 'Permanent', DATE '2012-01-16', 'Inactive', 'DW-10021', 900009, 'urbano.jose@example.test',      '+244923000021', 900001, 'Angolana',   'Cabinda',  900005, 900008, 900002, NULL,   900007, 900006),
    (900022, 'Valentina Costa',      'F', DATE '1998-05-31', 'Intern',    DATE '2026-07-01', 'Active',   'DW-10022', 900010, 'valentina.costa@example.test',   '+244923000022', 900003, 'Angolana',   'Luanda',   900002, 900010, 900007, 900012, 900006, 900001),
    (900023, 'Walter Fernandes',     'M', DATE '1985-10-26', 'Permanent', DATE '2017-04-03', 'Active',   'DW-10023', 900011, 'walter.fernandes@example.test',  '+244923000023', 900003, 'Angolana',   'Soyo',     900004, 900009, 900008, 900012, 900007, 900004),
    (900024, 'Yara Bernardo',        'F', DATE '1992-01-08', 'Permanent', DATE '2021-09-13', 'Active',   'DW-10024', 900012, 'yara.bernardo@example.test',     '+244923000024', 900001, 'Angolana',   'Luanda',   900001, 900012, 900002, 900002, 900004, 900003)
ON CONFLICT DO NOTHING;

INSERT INTO tbl_accomodations (id_accomodation, accomodation_name) VALUES
    (900001, 'Hotel Alvalade - Luanda'),
    (900002, 'Campo Kwanda - Soyo'),
    (900003, 'Malongo Camp - Cabinda'),
    (900004, 'Alojamento FPSO Girassol'),
    (900005, 'Alojamento FPSO Dalia'),
    (900006, 'Residencial Benguela'),
    (900007, 'Sem alojamento atribuido')
ON CONFLICT DO NOTHING;

INSERT INTO tbl_accomodation_employees (id_accomodation, id_employee)
SELECT v.id_accomodation, v.id_employee
FROM (VALUES
    (900004::bigint, 900003::bigint), (900004, 900004), (900004, 900015), (900004, 900016),
    (900005, 900005), (900005, 900006), (900005, 900017), (900005, 900018),
    (900002, 900007), (900002, 900008), (900002, 900019), (900002, 900020),
    (900003, 900009), (900003, 900010), (900003, 900011), (900003, 900023),
    (900001, 900001), (900001, 900002), (900001, 900013), (900001, 900014),
    (900006, 900012), (900006, 900024), (900007, 900021), (900007, 900022)
) AS v(id_accomodation, id_employee)
WHERE NOT EXISTS (
    SELECT 1 FROM tbl_accomodation_employees ae
    WHERE ae.id_accomodation = v.id_accomodation AND ae.id_employee = v.id_employee
);

-- Escalas: historico, turno actual, viagens, folgas, licencas e formacao.
INSERT INTO tbl_shift_calendar
    (calendar_id, start_day, end_day, employee_id, travel_reservation, work_status_id)
VALUES
    (900001, DATE '2026-10-26', DATE '2026-10-26', 900001, 900001, 900003),
    (900002, DATE '2026-10-27', DATE '2026-11-08', 900001, NULL,   900001),
    (900003, DATE '2026-11-09', DATE '2026-11-09', 900001, 900002, 900003),
    (900004, DATE '2026-10-28', DATE '2026-10-28', 900003, 900003, 900003),
    (900005, DATE '2026-10-29', DATE '2026-11-10', 900003, NULL,   900001),
    (900006, DATE '2026-11-11', DATE '2026-11-11', 900003, 900004, 900003),
    (900007, DATE '2026-11-02', DATE '2026-11-02', 900005, 900005, 900003),
    (900008, DATE '2026-11-03', DATE '2026-11-15', 900005, NULL,   900001),
    (900009, DATE '2026-11-16', DATE '2026-11-16', 900005, 900006, 900003),
    (900010, DATE '2026-11-05', DATE '2026-11-05', 900007, 900007, 900003),
    (900011, DATE '2026-11-06', DATE '2026-11-18', 900007, NULL,   900001),
    (900012, DATE '2026-11-19', DATE '2026-11-19', 900007, 900008, 900003),
    (900013, DATE '2026-11-09', DATE '2026-11-09', 900009, 900009, 900003),
    (900014, DATE '2026-11-10', DATE '2026-11-22', 900009, NULL,   900001),
    (900015, DATE '2026-11-23', DATE '2026-11-23', 900009, 900010, 900003),
    (900016, DATE '2026-11-12', DATE '2026-11-12', 900011, 900011, 900003),
    (900017, DATE '2026-11-13', DATE '2026-11-25', 900011, NULL,   900001),
    (900018, DATE '2026-11-26', DATE '2026-11-26', 900011, 900012, 900003),
    (900019, DATE '2026-10-27', DATE '2026-11-09', 900002, NULL,   900001),
    (900020, DATE '2026-11-10', DATE '2026-11-23', 900002, NULL,   900002),
    (900021, DATE '2026-10-29', DATE '2026-11-11', 900004, NULL,   900004),
    (900022, DATE '2026-10-25', DATE '2026-10-31', 900006, NULL,   900006),
    (900023, DATE '2026-11-01', DATE '2026-11-14', 900006, NULL,   900001),
    (900024, DATE '2026-10-28', DATE '2026-11-10', 900008, NULL,   900007),
    (900025, DATE '2026-11-11', DATE '2026-11-24', 900008, NULL,   900001),
    (900026, DATE '2026-10-20', DATE '2026-11-02', 900010, NULL,   900001),
    (900027, DATE '2026-11-03', DATE '2026-11-16', 900010, NULL,   900002),
    (900028, DATE '2026-10-15', DATE '2026-10-29', 900012, NULL,   900005),
    (900029, DATE '2026-10-30', DATE '2026-11-12', 900012, NULL,   900001),
    (900030, DATE '2026-10-28', DATE '2026-11-10', 900013, NULL,   900001),
    (900031, DATE '2026-10-28', DATE '2026-11-10', 900014, NULL,   900006),
    (900032, DATE '2026-11-01', DATE '2026-11-14', 900015, NULL,   900001),
    (900033, DATE '2026-11-01', DATE '2026-11-14', 900016, NULL,   900001),
    (900034, DATE '2026-11-03', DATE '2026-11-16', 900017, NULL,   900001),
    (900035, DATE '2026-10-20', DATE '2026-11-05', 900018, NULL,   900004),
    (900036, DATE '2026-11-06', DATE '2026-11-19', 900019, NULL,   900001),
    (900037, DATE '2026-11-06', DATE '2026-11-19', 900020, NULL,   900007),
    (900038, DATE '2026-10-28', DATE '2026-11-10', 900022, NULL,   900006),
    (900039, DATE '2026-11-13', DATE '2026-11-26', 900023, NULL,   900001),
    (900040, DATE '2026-10-27', DATE '2026-11-09', 900024, NULL,   900002)
ON CONFLICT DO NOTHING;

-- Ajusta as sequences para que novos registos criados pela API nao colidam com o seed.
SELECT setval(pg_get_serial_sequence('tbl_users', 'id_user'),
              GREATEST((SELECT COALESCE(MAX(id_user), 1) FROM tbl_users), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_company_details', 'id_company'),
              GREATEST((SELECT COALESCE(MAX(id_company), 1) FROM tbl_company_details), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_client', 'id_client'),
              GREATEST((SELECT COALESCE(MAX(id_client), 1) FROM tbl_client), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_client_departments', 'id_departamento'),
              GREATEST((SELECT COALESCE(MAX(id_departamento), 1) FROM tbl_client_departments), 1), true);
SELECT setval(pg_get_serial_sequence('work_area_facility_platform', 'id'),
              GREATEST((SELECT COALESCE(MAX(id), 1) FROM work_area_facility_platform), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_position', 'id_position_code'),
              GREATEST((SELECT COALESCE(MAX(id_position_code), 1) FROM tbl_position), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_address', 'id_address'),
              GREATEST((SELECT COALESCE(MAX(id_address), 1) FROM tbl_address), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_paid_times', 'id_paid_time'),
              GREATEST((SELECT COALESCE(MAX(id_paid_time), 1) FROM tbl_paid_times), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_work_status_code', 'work_status_id'),
              GREATEST((SELECT COALESCE(MAX(work_status_id), 1) FROM tbl_work_status_code), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_travel_reservation', 'id_travel_reservation'),
              GREATEST((SELECT COALESCE(MAX(id_travel_reservation), 1) FROM tbl_travel_reservation), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_projects', 'project_id'),
              GREATEST((SELECT COALESCE(MAX(project_id), 1) FROM tbl_projects), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_employee', 'id_employee'),
              GREATEST((SELECT COALESCE(MAX(id_employee), 1) FROM tbl_employee), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_accomodations', 'id_accomodation'),
              GREATEST((SELECT COALESCE(MAX(id_accomodation), 1) FROM tbl_accomodations), 1), true);
SELECT setval(pg_get_serial_sequence('tbl_shift_calendar', 'calendar_id'),
              GREATEST((SELECT COALESCE(MAX(calendar_id), 1) FROM tbl_shift_calendar), 1), true);

COMMIT;

-- Resumo esperado dos dados deste seed:
-- 2 users, 3 companies, 4 clients, 8 departments, 8 facilities,
-- 12 positions, 8 addresses, 6 paid-time types, 7 work statuses,
-- 12 travel reservations, 8 projects, 24 employees, 7 accommodations e 40 shifts.
