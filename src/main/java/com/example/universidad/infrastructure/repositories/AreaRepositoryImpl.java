package com.example.universidad.infrastructure.repositories;

import com.example.universidad.application.mappers.AreaMapper;
import com.example.universidad.domain.entities.Area;
import com.example.universidad.domain.repositories.AreaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AreaRepositoryImpl implements AreaRepository {
    
    private final JpaAreaRepository jpaAreaRepository;
    private final AreaMapper areaMapper;
    
    @Override
    public Area save(Area area) {
        var areaEntity = areaMapper.toEntity(area);
        var savedEntity = jpaAreaRepository.save(areaEntity);
        return areaMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Area> findById(Long id) {
        return jpaAreaRepository.findById(id)
                .map(areaMapper::toDomain);
    }
    
    @Override
    public List<Area> findAll() {
        var entities = jpaAreaRepository.findAll();
        return areaMapper.toDomainList(entities);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaAreaRepository.deleteById(id);
    }
    
    @Override
    public Optional<Area> findByNombre(String nombre) {
        return jpaAreaRepository.findByNombre(nombre)
                .map(areaMapper::toDomain);
    }
}
