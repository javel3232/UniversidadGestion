package com.example.universidad.application.services;

import com.example.universidad.application.dtos.CarreraDto;
import com.example.universidad.application.mappers.CarreraMapper;
import com.example.universidad.domain.repositories.CarreraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CarreraService {
    
    private final CarreraRepository carreraRepository;
    private final CarreraMapper carreraMapper;
    
    public CarreraDto createCarrera(CarreraDto carreraDto) {
        if (carreraRepository.findByNombre(carreraDto.getNombre()).isPresent()) {
            throw new RuntimeException("Ya existe una carrera con el nombre: " + carreraDto.getNombre());
        }
        
        var carrera = carreraMapper.toDomain(carreraDto);
        var savedCarrera = carreraRepository.save(carrera);
        return carreraMapper.toDto(savedCarrera);
    }
    
    @Transactional(readOnly = true)
    public CarreraDto getCarreraById(Long id) {
        var carrera = carreraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada con ID: " + id));
        return carreraMapper.toDto(carrera);
    }
    
    @Transactional(readOnly = true)
    public List<CarreraDto> getAllCarreras() {
        var carreras = carreraRepository.findAll();
        return carreraMapper.toDtoList(carreras);
    }
    
    public CarreraDto updateCarrera(Long id, CarreraDto carreraDto) {
        var existingCarrera = carreraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada con ID: " + id));
        
        var carreraWithSameName = carreraRepository.findByNombre(carreraDto.getNombre());
        if (carreraWithSameName.isPresent() && !carreraWithSameName.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe una carrera con el nombre: " + carreraDto.getNombre());
        }
        
        existingCarrera.setNombre(carreraDto.getNombre());
        existingCarrera.setDescripcion(carreraDto.getDescripcion());
        existingCarrera.setDuracionSemestres(carreraDto.getDuracionSemestres());
        
        var updatedCarrera = carreraRepository.save(existingCarrera);
        return carreraMapper.toDto(updatedCarrera);
    }
    
    public void deleteCarrera(Long id) {
        if (!carreraRepository.findById(id).isPresent()) {
            throw new RuntimeException("Carrera no encontrada con ID: " + id);
        }
        carreraRepository.deleteById(id);
    }
}
