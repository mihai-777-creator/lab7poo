package com.example.demo.controller;

import com.example.demo.entity.ProduseAlimentare;
import com.example.demo.service.ProduseAlimentareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produse-alimentare")
public class ProduseAlimentareController {

    @Autowired
    private ProduseAlimentareService service;

    @GetMapping
    public List<ProduseAlimentare> getAll() {
        return service.getAll();
    }

    @PostMapping
    public String create(@RequestBody ProduseAlimentare produs) {
        service.create(produs);
        return "Produs alimentar creat cu succes!";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Integer id,
                         @RequestBody ProduseAlimentare produsNou) {
        service.update(id, produsNou);
        return "Produs alimentar actualizat!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Produs alimentar șters!";
    }
}
