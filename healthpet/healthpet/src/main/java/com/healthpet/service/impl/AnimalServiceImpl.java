package com.healthpet.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.healthpet.model.Animal;
import com.healthpet.repository.AnimalRepository;
import com.healthpet.service.AnimalService;

@Service
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository repository;

    public AnimalServiceImpl(AnimalRepository repository) {
        this.repository = repository;
    }

    @Override
    public Animal cadastrar(Animal animal) {
        return repository.save(animal);
    }

    @Override
    public List<Animal> listar() {
        return repository.findAll();
    }

    @Override
    public Animal buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal não encontrado"));
    }

    @Override
    public Animal atualizar(Long id, Animal animal) {
        Animal existente = buscarPorId(id);

        existente.setNome(animal.getNome());
        existente.setIdade(animal.getIdade());
        existente.setEspecie(animal.getEspecie());

        return repository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
