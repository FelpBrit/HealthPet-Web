package com.healthpet.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthpet.model.Cachorro;
import com.healthpet.service.CachorroService;

@RestController
@RequestMapping("/cachorros")
@CrossOrigin(origins = "*")
public class CachorroController {

    private final CachorroService service;

    public CachorroController(CachorroService service) {
        this.service = service;
    }

    @PostMapping
    public Cachorro cadastrar(@RequestBody Cachorro cachorro) {
        return service.cadastrar(cachorro);
    }

    @GetMapping
    public List<Cachorro> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Cachorro buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Cachorro atualizar(@PathVariable Long id, @RequestBody Cachorro cachorro) {
        return service.atualizar(id, cachorro);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
