package com.healthpet.service;

import java.util.List;

import com.healthpet.model.Animal;

public interface AnimalService {

    Animal cadastrar(Animal animal);
    List<Animal> listar();
    Animal buscarPorId(Long id);
    Animal atualizar(Long id, Animal animal);
    void deletar(Long id);
}
