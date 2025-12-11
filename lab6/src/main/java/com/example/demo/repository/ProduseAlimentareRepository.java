package com.example.demo.repository;

import com.example.demo.entity.ProduseAlimentare;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public class ProduseAlimentareRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<ProduseAlimentare> getAll() {
        String sql = "SELECT * FROM produse_alimentare";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new ProduseAlimentare(
                rs.getInt("id"),
                rs.getInt("categorie_id"),
                rs.getDate("data_expirare").toLocalDate(),
                rs.getBoolean("este_bio")
        ));
    }

    public void create(ProduseAlimentare produs) {
        String sql = "INSERT INTO produse_alimentare (categorie_id, data_expirare, este_bio) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                produs.getCategorieId(),
                Date.valueOf(produs.getDataExpirare()),
                produs.getEsteBio()
        );
    }

    public void update(Integer id, ProduseAlimentare produsNou) {
        String sql = "UPDATE produse_alimentare SET categorie_id = ?, data_expirare = ?, este_bio = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                produsNou.getCategorieId(),
                Date.valueOf(produsNou.getDataExpirare()),
                produsNou.getEsteBio(),
                id
        );
    }

    public void delete(Integer id) {
        String sql = "DELETE FROM produse_alimentare WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
