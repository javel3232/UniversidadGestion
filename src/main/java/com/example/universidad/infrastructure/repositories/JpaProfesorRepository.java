package com.example.universidad.infrastructure.repositories;

import com.example.universidad.infrastructure.entities.ProfesorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaProfesorRepository extends JpaRepository<ProfesorEntity, Long> {
    Optional<ProfesorEntity> findByEmail(String email);
    List<ProfesorEntity> findByAreaId(Long areaId);
}
