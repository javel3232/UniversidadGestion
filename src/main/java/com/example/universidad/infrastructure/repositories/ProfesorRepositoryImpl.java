package com.example.universidad.infrastructure.repositories;

import com.example.universidad.application.mappers.ProfesorMapper;
import com.example.universidad.domain.entities.Profesor;
import com.example.universidad.domain.repositories.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProfesorRepositoryImpl implements ProfesorRepository {
    
    private final JpaProfesorRepository jpaProfesorRepository;
    private final ProfesorMapper profesorMapper;
    
    @Override
    public Profesor save(Profesor profesor) {
        var profesorEntity = profesorMapper.toEntity(profesor);
        var savedEntity = jpaProfesorRepository.save(profesorEntity);
        return profesorMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Profesor> findById(Long id) {
        return jpaProfesorRepository.findById(id)
                .map(profesorMapper::toDomain);
    }
    
    @Override
    public List<Profesor> findAll() {
        var entities = jpaProfesorRepository.findAll();
        return profesorMapper.toDomainList(entities);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaProfesorRepository.deleteById(id);
    }
    
    @Override
    public Optional<Profesor> findByEmail(String email) {
        return jpaProfesorRepository.findByEmail(email)
                .map(profesorMapper::toDomain);
    }
    
    @Override
    public List<Profesor> findByAreaId(Long areaId) {
        var entities = jpaProfesorRepository.findByAreaId(areaId);
        return profesorMapper.toDomainList(entities);
    }
}
