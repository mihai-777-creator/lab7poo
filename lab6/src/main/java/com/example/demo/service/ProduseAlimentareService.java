package com.example.demo.service;

import com.example.demo.entity.ProduseAlimentare;
import java.util.List;

public interface ProduseAlimentareService {

    void create(ProduseAlimentare produs);

    List<ProduseAlimentare> getAll();

    void update(Integer id, ProduseAlimentare produsNou);

    void delete(Integer id);
}
