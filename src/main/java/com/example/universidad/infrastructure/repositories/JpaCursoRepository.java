package com.example.universidad.infrastructure.repositories;

import com.example.universidad.infrastructure.entities.CursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaCursoRepository extends JpaRepository<CursoEntity, Long> {
    Optional<CursoEntity> findByCodigo(String codigo);
    List<CursoEntity> findByCarreraId(Long carreraId);
    List<CursoEntity> findByProfesorId(Long profesorId);
}
