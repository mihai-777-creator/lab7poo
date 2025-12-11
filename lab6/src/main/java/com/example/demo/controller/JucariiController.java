package com.example.demo.controller;

import com.example.demo.entity.Jucarii;
import com.example.demo.service.JucariiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jucarii")
public class JucariiController {

    @Autowired
    private JucariiService jucariiService;

    @GetMapping
    public List<Jucarii> getAll() {
        return jucariiService.getAll();
    }

    @PostMapping
    public String create(@RequestBody Jucarii jucarie) {
        jucariiService.create(jucarie);
        return "Jucărie creată cu succes!";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Integer id,
                         @RequestBody Jucarii jucarieNoua) {
        jucariiService.update(id, jucarieNoua);
        return "Jucărie actualizată!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        jucariiService.delete(id);
        return "Jucărie ștearsă!";
    }
}
