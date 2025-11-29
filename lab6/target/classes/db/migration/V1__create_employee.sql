CREATE TABLE employee (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    type VARCHAR(50) NOT NULL,
    license_category VARCHAR(10),
    experience_years INT
);