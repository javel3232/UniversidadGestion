package com.example.universidad.presentation.controllers;

import com.example.universidad.application.dtos.CarreraDto;
import com.example.universidad.application.services.CarreraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carreras")
@RequiredArgsConstructor
public class CarreraController {
    
    private final CarreraService carreraService;
    
    @PostMapping
    public ResponseEntity<CarreraDto> createCarrera(@Valid @RequestBody CarreraDto carreraDto) {
        var createdCarrera = carreraService.createCarrera(carreraDto);
        return new ResponseEntity<>(createdCarrera, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CarreraDto> getCarreraById(@PathVariable Long id) {
        var carrera = carreraService.getCarreraById(id);
        return ResponseEntity.ok(carrera);
    }
    
    @GetMapping
    public ResponseEntity<List<CarreraDto>> getAllCarreras() {
        var carreras = carreraService.getAllCarreras();
        return ResponseEntity.ok(carreras);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CarreraDto> updateCarrera(@PathVariable Long id, @Valid @RequestBody CarreraDto carreraDto) {
        var updatedCarrera = carreraService.updateCarrera(id, carreraDto);
        return ResponseEntity.ok(updatedCarrera);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarrera(@PathVariable Long id) {
        carreraService.deleteCarrera(id);
        return ResponseEntity.noContent().build();
    }
}
