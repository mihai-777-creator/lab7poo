package com.example.demo.service.impl;

import com.example.demo.entity.ProduseAlimentare;
import com.example.demo.repository.ProduseAlimentareRepository;
import com.example.demo.service.ProduseAlimentareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduseAlimentareServiceImpl implements ProduseAlimentareService {

    @Autowired
    private ProduseAlimentareRepository repository;

    @Override
    public void create(ProduseAlimentare produs) {
        repository.create(produs);
    }

    @Override
    public List<ProduseAlimentare> getAll() {
        return repository.getAll();
    }

    @Override
    public void update(Integer id, ProduseAlimentare produsNou) {
        repository.update(id, produsNou);
    }

    @Override
    public void delete(Integer id) {
        repository.delete(id);
    }
}
