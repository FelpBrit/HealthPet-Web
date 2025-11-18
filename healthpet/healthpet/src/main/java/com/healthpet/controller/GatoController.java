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

import com.healthpet.model.Gato;
import com.healthpet.service.GatoService;

@RestController
@RequestMapping("/gatos")
@CrossOrigin(origins = "*")
public class GatoController {

    private final GatoService service;

    public GatoController(GatoService service) {
        this.service = service;
    }

    @PostMapping
    public Gato cadastrar(@RequestBody Gato gato) {
        return service.cadastrar(gato);
    }

    @GetMapping
    public List<Gato> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Gato buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Gato atualizar(@PathVariable Long id, @RequestBody Gato gato) {
        return service.atualizar(id, gato);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
