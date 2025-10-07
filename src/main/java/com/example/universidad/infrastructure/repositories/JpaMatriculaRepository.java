package com.example.universidad.infrastructure.repositories;

import com.example.universidad.infrastructure.entities.MatriculaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaMatriculaRepository extends JpaRepository<MatriculaEntity, Long> {
    List<MatriculaEntity> findByEstudianteId(Long estudianteId);
    List<MatriculaEntity> findByCursoId(Long cursoId);
    Optional<MatriculaEntity> findByEstudianteIdAndCursoId(Long estudianteId, Long cursoId);
    List<MatriculaEntity> findByEstado(String estado);
}
