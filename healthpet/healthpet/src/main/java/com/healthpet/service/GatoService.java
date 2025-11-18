package com.healthpet.service;

import java.util.List;

import com.healthpet.model.Gato;

public interface GatoService {

    Gato cadastrar(Gato gato);

    List<Gato> listar();

    Gato buscarPorId(Long id);

    Gato atualizar(Long id, Gato gato);

    void deletar(Long id);
}
