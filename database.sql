CREATE DATABASE IF NOT EXISTS tcomplex_db;
USE tcomplex_db;

CREATE TABLE IF NOT EXISTS rental_space (
    code VARCHAR(20) PRIMARY KEY,
    area DOUBLE NOT NULL,
    status VARCHAR(50) NOT NULL,
    floor INT NOT NULL,
    office_type VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    rent_price DECIMAL(15, 2) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL
);

INSERT INTO rental_space (code, area, status, floor, office_type, description, rent_price, start_date, end_date)
VALUES
('MB0-01-01', 100, 'Trống', 2, 'Văn phòng chia sẻ', 'Mặt bằng gần thang máy', 2000000, '2026-01-01', '2026-08-01'),
('MB0-02-02', 240, 'Hạ tầng', 5, 'Văn phòng trọn gói', 'Có nội thất cơ bản', 5000000, '2026-02-15', '2026-10-20');
