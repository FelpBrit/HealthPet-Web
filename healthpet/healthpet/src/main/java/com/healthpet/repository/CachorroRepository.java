package com.healthpet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.healthpet.model.Cachorro;

public interface CachorroRepository extends JpaRepository<Cachorro, Long> {
}
