package com.healthpet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.healthpet.model.Gato;

public interface GatoRepository extends JpaRepository<Gato, Long> {
}
