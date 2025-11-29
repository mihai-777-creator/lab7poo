package com.example.demo.repository;

import com.example.demo.entity.Bus;
import com.example.demo.entity.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BusRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void create(Bus b) {
        String sql = "INSERT INTO bus (number_plate, capacity, driver_id) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                b.getNumberPlate(),
                b.getCapacity(),
                b.getAssignedDriver().getId()
        );
    }

    public List<Bus> getAll() {
        String sql = "SELECT b.id, b.number_plate, b.capacity, d.id AS driver_id, d.full_name, d.age, d.license_category, d.experience_years " +
                     "FROM bus b JOIN employee d ON b.driver_id = d.id";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Bus(
                rs.getInt("id"),
                rs.getString("number_plate"),
                rs.getInt("capacity"),
                new Driver(
                        rs.getInt("driver_id"),
                        rs.getString("full_name"),
                        rs.getInt("age"),
                        rs.getString("license_category"),
                        rs.getInt("experience_years")
                )
        ));
    }
}
