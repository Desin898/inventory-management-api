-- Seed Plants
INSERT INTO plants (id, plant_code, location, manager_name) VALUES (1, 'PLANT-COLOMBO', 'Colombo 04', 'K. Perera');
INSERT INTO plants (id, plant_code, location, manager_name) VALUES (2, 'PLANT-KANDY', 'Kandy Industrial Zone', 'S. Ramanayake');

-- Seed Machines (status mapped to Enum: OPERATIONAL, UNDER_MAINTENANCE, CRITICAL)
INSERT INTO machines (id, serial_number, name, category, status, last_maintenance_date, plant_id)
VALUES (1, 'MC-JUKI-001', 'JUKI High Speed Single Needle', 'Sewing', 'OPERATIONAL', '2026-07-01', 1);

INSERT INTO machines (id, serial_number, name, category, status, last_maintenance_date, plant_id)
VALUES (2, 'MC-BRO-002', 'Brother Direct Drive Lockstitch', 'Sewing', 'UNDER_MAINTENANCE', '2026-06-15', 1);

INSERT INTO machines (id, serial_number, name, category, status, last_maintenance_date, plant_id)
VALUES (3, 'MC-EAST-003', 'Eastman Straight Knife Cutter', 'Cutting', 'CRITICAL', '2026-05-20', 2);

-- Seed Spare Parts
INSERT INTO spare_parts (id, part_code, name, stock_quantity, minimum_threshold, unit_price)
VALUES (1, 'SP-NEEDLE-01', 'Groz-Beckert DBx1 Needles (Pack)', 45, 10, 1200.00);

INSERT INTO spare_parts (id, part_code, name, stock_quantity, minimum_threshold, unit_price)
VALUES (2, 'SP-BELT-02', 'V-Belt 38 Inch', 4, 10, 850.00);

-- Seed Work Orders (priority: HIGH, status: OPEN)
INSERT INTO work_orders (id, description, priority, status, created_at, machine_id)
VALUES (1, 'Motor noise during high-speed run', 'HIGH', 'OPEN', CURRENT_TIMESTAMP, 2);