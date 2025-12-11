package com.example.demo.repository;

import com.example.demo.entity.Imbracaminte;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ImbracaminteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Imbracaminte> getAll() {
        String sql = "SELECT * FROM imbracaminte";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Imbracaminte(
                rs.getInt("id"),
                rs.getInt("categorie_id"),
                rs.getString("marime"),
                rs.getString("material"),
                rs.getString("pret")
        ));
    }

    public void create(Imbracaminte imbracaminte) {
        String sql = "INSERT INTO imbracaminte (categorie_id, marime, material, pret) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                imbracaminte.getCategorieId(),
                imbracaminte.getMarime(),
                imbracaminte.getMaterial(),
                imbracaminte.getPret()
        );
    }

    public void update(Integer id, Imbracaminte imbracaminteNoua) {
        String sql = "UPDATE imbracaminte SET categorie_id = ?, marime = ?, material = ?, pret = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                imbracaminteNoua.getCategorieId(),
                imbracaminteNoua.getMarime(),
                imbracaminteNoua.getMaterial(),
                imbracaminteNoua.getPret(),
                id
        );
    }

    public void delete(Integer id) {
        String sql = "DELETE FROM imbracaminte WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
