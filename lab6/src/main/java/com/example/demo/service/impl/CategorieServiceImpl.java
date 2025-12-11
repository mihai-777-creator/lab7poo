package com.example.demo.service.impl;

import com.example.demo.entity.Categorie;
import com.example.demo.repository.CategorieRepository;
import com.example.demo.service.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieServiceImpl implements CategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    @Override
    public void create(Categorie categorie) {
        categorieRepository.create(categorie);
    }

    @Override
    public List<Categorie> getAll() {
        return categorieRepository.getAll();
    }

    @Override
    public void update(Integer id, Categorie categorieNoua) {
        categorieRepository.update(id, categorieNoua);
    }

    @Override
    public void delete(Integer id) {
        categorieRepository.delete(id);
    }
}
