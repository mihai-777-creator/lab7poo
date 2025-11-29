package com.example.demo.repository;

import com.example.demo.entity.Route;
import com.example.demo.entity.RouteStation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RouteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void create(Route r) {
        String sql = "INSERT INTO route (route_number) VALUES (?) RETURNING id";
        Integer routeId = jdbcTemplate.queryForObject(sql, Integer.class, r.getRouteNumber());

        for (RouteStation st : r.getStations()) {
            jdbcTemplate.update("INSERT INTO route_station (route_id, station_name, order_number) VALUES (?, ?, ?)",
                    routeId, st.getStationName(), st.getOrderNumber());
        }
    }

    public List<Route> getAll() {
        String sql = "SELECT * FROM route";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Route r = new Route(
                    rs.getInt("id"),
                    rs.getString("route_number")
            );

            List<RouteStation> stations = jdbcTemplate.query(
                    "SELECT * FROM route_station WHERE route_id = ? ORDER BY order_number",
                    (rs2, rowNum2) -> new RouteStation(
                            rs2.getString("station_name"),
                            rs2.getInt("order_number")
                    ), rs.getInt("id")
            );

            r.getStations().addAll(stations);
            return r;
        });
    }
}
