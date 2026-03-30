INSERT INTO users (username, password, role, active) VALUES
('adm','adm','ADMIN',true),
('user','user','USER',true);

INSERT INTO book (name, author, category, status, cost, procurement_date) VALUES
('Physics Basics','A Einstein','Science','AVAILABLE',300,'2024-01-01'),
('Economics 101','A Smith','Economics','AVAILABLE',250,'2024-02-01'),
('Fiction Tales','J Doe','Fiction','AVAILABLE',200,'2024-03-01');

INSERT INTO membership (name, phone, address, aadhar, start_date, end_date, status, fine_pending) VALUES
('Rahul','9999999999','Bhubaneswar','123456789012','2025-01-01','2025-07-01','ACTIVE',0),
('Anita','8888888888','Cuttack','987654321098','2025-01-01','2026-01-01','ACTIVE',0);
