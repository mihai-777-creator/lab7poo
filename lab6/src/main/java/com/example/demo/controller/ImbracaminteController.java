package com.example.demo.controller;

import com.example.demo.entity.Imbracaminte;
import com.example.demo.service.ImbracaminteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/imbracaminte")
public class ImbracaminteController {

    @Autowired
    private ImbracaminteService imbracaminteService;

    @GetMapping
    public List<Imbracaminte> getAll() {
        return imbracaminteService.getAll();
    }

    @PostMapping
    public String create(@RequestBody Imbracaminte imbracaminte) {
        imbracaminteService.create(imbracaminte);
        return "Imbracaminte creată cu succes!";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Integer id,
                         @RequestBody Imbracaminte imbracaminteNoua) {
        imbracaminteService.update(id, imbracaminteNoua);
        return "Imbracaminte actualizată!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        imbracaminteService.delete(id);
        return "Imbracaminte ștearsă!";
    }
}
