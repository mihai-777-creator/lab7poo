package com.example.demo.repository;

import com.example.demo.entity.Jucarii;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JucariiRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Jucarii> getAll() {
        String sql = "SELECT * FROM jucarii";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Jucarii(
                rs.getInt("id"),
                rs.getInt("categorie_id"),
                rs.getInt("varsta_minima"),
                rs.getString("tip")
        ));
    }

    public void create(Jucarii jucarie) {
        String sql = "INSERT INTO jucarii (categorie_id, varsta_minima, tip) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                jucarie.getCategorieId(),
                jucarie.getVarstaMinima(),
                jucarie.getTip()
        );
    }

    public void update(Integer id, Jucarii jucarieNoua) {
        String sql = "UPDATE jucarii SET categorie_id = ?, varsta_minima = ?, tip = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                jucarieNoua.getCategorieId(),
                jucarieNoua.getVarstaMinima(),
                jucarieNoua.getTip(),
                id
        );
    }

    public void delete(Integer id) {
        String sql = "DELETE FROM jucarii WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
