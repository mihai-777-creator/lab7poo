package com.example.demo.repository;

import com.example.demo.entity.Bus;
import com.example.demo.entity.Driver;
import com.example.demo.entity.Trip;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class TripRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void create(Trip t) {
        String sql = "INSERT INTO trip (bus_id, driver_id, departure_time, arrival_time) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                t.getBus().getId(),
                t.getDriver().getId(),
                t.getDepartureTime(),
                t.getArrivalTime()
        );
    }

    public List<Trip> getAll() {
        String sql = """
            SELECT t.*, 
                   b.number_plate, b.capacity,
                   d.full_name, d.age, d.license_category, d.experience_years
            FROM trip t
            JOIN bus b ON t.bus_id = b.id
            JOIN employee d ON t.driver_id = d.id
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Trip(
                rs.getInt("id"),
                new Bus(
                        rs.getInt("bus_id"),
                        rs.getString("number_plate"),
                        rs.getInt("capacity"),
                        null // nu încărcăm driverul din bus aici
                ),
                new Driver(
                        rs.getInt("driver_id"),
                        rs.getString("full_name"),
                        rs.getInt("age"),
                        rs.getString("license_category"),
                        rs.getInt("experience_years")
                ),
                rs.getTimestamp("departure_time").toLocalDateTime(),
                rs.getTimestamp("arrival_time").toLocalDateTime()
        ));
    }
}
