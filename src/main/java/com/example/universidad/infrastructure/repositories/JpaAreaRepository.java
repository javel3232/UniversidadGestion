package com.example.universidad.infrastructure.repositories;

import com.example.universidad.infrastructure.entities.AreaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaAreaRepository extends JpaRepository<AreaEntity, Long> {
    Optional<AreaEntity> findByNombre(String nombre);
}
