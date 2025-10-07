package com.example.universidad.infrastructure.repositories;

import com.example.universidad.infrastructure.entities.EstudianteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaEstudianteRepository extends JpaRepository<EstudianteEntity, Long> {
    Optional<EstudianteEntity> findByEmail(String email);
    Optional<EstudianteEntity> findByNumeroEstudiante(String numeroEstudiante);
    List<EstudianteEntity> findByCarreraId(Long carreraId);
}
