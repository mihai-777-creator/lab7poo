CREATE TABLE bus (
    id SERIAL PRIMARY KEY,
    number_plate VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    driver_id INT NOT NULL REFERENCES employee(id)
);
