package com.healthpet.service;

import java.util.List;

import com.healthpet.model.Cachorro;

public interface CachorroService {

    Cachorro cadastrar(Cachorro cachorro);

    List<Cachorro> listar();

    Cachorro buscarPorId(Long id);

    Cachorro atualizar(Long id, Cachorro cachorro);

    void deletar(Long id);
}
