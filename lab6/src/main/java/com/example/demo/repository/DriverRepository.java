package com.example.demo.repository;

import com.example.demo.entity.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DriverRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void create(Driver d) {
        String sql = "INSERT INTO employee (full_name, age, type, license_category, experience_years) " +
                     "VALUES (?, ?, 'driver', ?, ?)";
        jdbcTemplate.update(sql,
                d.getFullName(),
                d.getAge(),
                d.getLicenseCategory(),
                d.getExperienceYears()
        );
    }

    public List<Driver> getAll() {
        String sql = "SELECT * FROM employee WHERE type = 'driver'";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Driver(
                rs.getInt("id"),
                rs.getString("full_name"),
                rs.getInt("age"),
                rs.getString("license_category"),
                rs.getInt("experience_years")
        ));
    }
}
