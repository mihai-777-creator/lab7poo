CREATE TABLE route_station (
    id SERIAL PRIMARY KEY,
    route_id INT NOT NULL REFERENCES route(id) ON DELETE CASCADE,
    station_name VARCHAR(255) NOT NULL,
    order_number INT NOT NULL
);