package com.example.demo.repository;

import com.example.demo.entity.Categorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategorieRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Categorie> getAll() {
        String sql = "SELECT * FROM categorie";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Categorie(
                rs.getInt("id"),
                rs.getString("nume"),
                rs.getString("descriere")
        ));
    }

    public void create(Categorie categorie) {
        String sql = "INSERT INTO categorie (nume, descriere) VALUES (?, ?)";
        jdbcTemplate.update(sql, categorie.getNume(), categorie.getDescriere());
    }

    public void update(Integer id, Categorie categorieNoua) {
        String sql = "UPDATE categorie SET nume = ?, descriere = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                categorieNoua.getNume(),
                categorieNoua.getDescriere(),
                id
        );
    }

    public void delete(Integer id) {
        String sql = "DELETE FROM categorie WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
