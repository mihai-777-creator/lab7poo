CREATE TABLE trip (
    id SERIAL PRIMARY KEY,
    bus_id INT NOT NULL REFERENCES bus(id),
    driver_id INT NOT NULL REFERENCES employee(id),
    departure_time TIMESTAMP NOT NULL,
    arrival_time TIMESTAMP NOT NULL
);