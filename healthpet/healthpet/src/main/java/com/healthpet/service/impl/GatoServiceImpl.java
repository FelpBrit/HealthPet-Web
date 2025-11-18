package com.healthpet.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthpet.model.Gato;
import com.healthpet.repository.GatoRepository;
import com.healthpet.service.GatoService;

@Service
public class GatoServiceImpl implements GatoService {

    @Autowired
    private GatoRepository repository;

    @Override
    public Gato cadastrar(Gato gato) {
        return repository.save(gato);
    }

    @Override
    public List<Gato> listar() {
        return repository.findAll();
    }

    @Override
    public Gato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gato não encontrado"));
    }

    @Override
    public Gato atualizar(Long id, Gato gato) {
        Gato existente = buscarPorId(id);

        existente.setNome(gato.getNome());
        existente.setIdade(gato.getIdade());
        existente.setRaca(gato.getRaca());

        return repository.save(existente);
    }

    @Override
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
