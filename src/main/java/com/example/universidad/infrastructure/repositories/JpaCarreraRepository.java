package com.example.universidad.infrastructure.repositories;

import com.example.universidad.infrastructure.entities.CarreraEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaCarreraRepository extends JpaRepository<CarreraEntity, Long> {
    Optional<CarreraEntity> findByNombre(String nombre);
}
