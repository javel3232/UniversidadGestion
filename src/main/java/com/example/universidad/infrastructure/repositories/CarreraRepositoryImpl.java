package com.example.universidad.infrastructure.repositories;

import com.example.universidad.application.mappers.CarreraMapper;
import com.example.universidad.domain.entities.Carrera;
import com.example.universidad.domain.repositories.CarreraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CarreraRepositoryImpl implements CarreraRepository {
    
    private final JpaCarreraRepository jpaCarreraRepository;
    private final CarreraMapper carreraMapper;
    
    @Override
    public Carrera save(Carrera carrera) {
        var carreraEntity = carreraMapper.toEntity(carrera);
        var savedEntity = jpaCarreraRepository.save(carreraEntity);
        return carreraMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Carrera> findById(Long id) {
        return jpaCarreraRepository.findById(id)
                .map(carreraMapper::toDomain);
    }
    
    @Override
    public List<Carrera> findAll() {
        var entities = jpaCarreraRepository.findAll();
        return carreraMapper.toDomainList(entities);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaCarreraRepository.deleteById(id);
    }
    
    @Override
    public Optional<Carrera> findByNombre(String nombre) {
        return jpaCarreraRepository.findByNombre(nombre)
                .map(carreraMapper::toDomain);
    }
}
