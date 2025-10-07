package com.example.universidad.application.services;

import com.example.universidad.application.dtos.AreaDto;
import com.example.universidad.application.mappers.AreaMapper;
import com.example.universidad.domain.repositories.AreaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AreaService {
    
    private final AreaRepository areaRepository;
    private final AreaMapper areaMapper;
    
    public AreaDto createArea(AreaDto areaDto) {
        if (areaRepository.findByNombre(areaDto.getNombre()).isPresent()) {
            throw new RuntimeException("Ya existe un área con el nombre: " + areaDto.getNombre());
        }
        
        var area = areaMapper.toDomain(areaDto);
        var savedArea = areaRepository.save(area);
        return areaMapper.toDto(savedArea);
    }
    
    @Transactional(readOnly = true)
    public AreaDto getAreaById(Long id) {
        var area = areaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Área no encontrada con ID: " + id));
        return areaMapper.toDto(area);
    }
    
    @Transactional(readOnly = true)
    public List<AreaDto> getAllAreas() {
        var areas = areaRepository.findAll();
        return areaMapper.toDtoList(areas);
    }
    
    public AreaDto updateArea(Long id, AreaDto areaDto) {
        var existingArea = areaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Área no encontrada con ID: " + id));
        
        var areaWithSameName = areaRepository.findByNombre(areaDto.getNombre());
        if (areaWithSameName.isPresent() && !areaWithSameName.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe un área con el nombre: " + areaDto.getNombre());
        }
        
        existingArea.setNombre(areaDto.getNombre());
        existingArea.setDescripcion(areaDto.getDescripcion());
        
        var updatedArea = areaRepository.save(existingArea);
        return areaMapper.toDto(updatedArea);
    }
    
    public void deleteArea(Long id) {
        if (!areaRepository.findById(id).isPresent()) {
            throw new RuntimeException("Área no encontrada con ID: " + id);
        }
        areaRepository.deleteById(id);
    }
}
