package com.healthpet.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthpet.model.Cachorro;
import com.healthpet.repository.CachorroRepository;
import com.healthpet.service.CachorroService;

@Service
public class CachorroServiceImpl implements CachorroService {

    @Autowired
    private CachorroRepository repository;

    @Override
    public Cachorro cadastrar(Cachorro cachorro) {
        return repository.save(cachorro);
    }

    @Override
    public List<Cachorro> listar() {
        return repository.findAll();
    }

    @Override
    public Cachorro buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cachorro não encontrado"));
    }

    @Override
    public Cachorro atualizar(Long id, Cachorro cachorro) {
        Cachorro existente = buscarPorId(id);

        existente.setNome(cachorro.getNome());
        existente.setIdade(cachorro.getIdade());
        existente.setRaca(cachorro.getRaca());

        return repository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
