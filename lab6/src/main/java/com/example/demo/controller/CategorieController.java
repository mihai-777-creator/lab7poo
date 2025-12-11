package com.example.demo.controller;

import com.example.demo.entity.Categorie;
import com.example.demo.service.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorii")
public class CategorieController {

    @Autowired
    private CategorieService categorieService;

    @GetMapping
    public List<Categorie> getAll() {
        return categorieService.getAll();
    }

    @PostMapping
    public String create(@RequestBody Categorie categorie) {
        categorieService.create(categorie);
        return "Categorie creată cu succes!";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Integer id,
                         @RequestBody Categorie categorieNoua) {
        categorieService.update(id, categorieNoua);
        return "Categoria a fost actualizată!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        categorieService.delete(id);
        return "Categoria a fost ștearsă!";
    }
}
