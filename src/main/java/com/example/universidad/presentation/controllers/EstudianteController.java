package com.example.universidad.presentation.controllers;

import com.example.universidad.application.dtos.EstudianteDto;
import com.example.universidad.application.services.EstudianteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {
    
    private final EstudianteService estudianteService;
    
    @PostMapping
    public ResponseEntity<EstudianteDto> createEstudiante(@Valid @RequestBody EstudianteDto estudianteDto) {
        var createdEstudiante = estudianteService.createEstudiante(estudianteDto);
        return new ResponseEntity<>(createdEstudiante, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDto> getEstudianteById(@PathVariable Long id) {
        var estudiante = estudianteService.getEstudianteById(id);
        return ResponseEntity.ok(estudiante);
    }
    
    @GetMapping
    public ResponseEntity<List<EstudianteDto>> getAllEstudiantes() {
        var estudiantes = estudianteService.getAllEstudiantes();
        return ResponseEntity.ok(estudiantes);
    }
    
    @GetMapping("/carrera/{carreraId}")
    public ResponseEntity<List<EstudianteDto>> getEstudiantesByCarrera(@PathVariable Long carreraId) {
        var estudiantes = estudianteService.getEstudiantesByCarrera(carreraId);
        return ResponseEntity.ok(estudiantes);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<EstudianteDto> updateEstudiante(@PathVariable Long id, @Valid @RequestBody EstudianteDto estudianteDto) {
        var updatedEstudiante = estudianteService.updateEstudiante(id, estudianteDto);
        return ResponseEntity.ok(updatedEstudiante);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstudiante(@PathVariable Long id) {
        estudianteService.deleteEstudiante(id);
        return ResponseEntity.noContent().build();
    }
}
