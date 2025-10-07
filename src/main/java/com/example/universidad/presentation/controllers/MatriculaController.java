package com.example.universidad.presentation.controllers;

import com.example.universidad.application.dtos.MatriculaDto;
import com.example.universidad.application.services.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
@RequiredArgsConstructor
public class MatriculaController {
    
    private final MatriculaService matriculaService;
    
    @PostMapping
    public ResponseEntity<MatriculaDto> crearMatricula(@Valid @RequestBody MatriculaDto matriculaDto) {
        var createdMatricula = matriculaService.crearMatricula(matriculaDto);
        return new ResponseEntity<>(createdMatricula, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MatriculaDto> getMatriculaById(@PathVariable Long id) {
        var matricula = matriculaService.getMatriculaById(id);
        return ResponseEntity.ok(matricula);
    }
    
    @GetMapping
    public ResponseEntity<List<MatriculaDto>> getAllMatriculas() {
        var matriculas = matriculaService.getAllMatriculas();
        return ResponseEntity.ok(matriculas);
    }
    
    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<MatriculaDto>> getMatriculasPorEstudiante(@PathVariable Long estudianteId) {
        var matriculas = matriculaService.getMatriculasPorEstudiante(estudianteId);
        return ResponseEntity.ok(matriculas);
    }
    
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<MatriculaDto>> getMatriculasPorCurso(@PathVariable Long cursoId) {
        var matriculas = matriculaService.getMatriculasPorCurso(cursoId);
        return ResponseEntity.ok(matriculas);
    }
    
    @PutMapping("/{matriculaId}/calificacion")
    public ResponseEntity<MatriculaDto> actualizarCalificacion(
            @PathVariable Long matriculaId, 
            @RequestParam Double calificacion) {
        var updatedMatricula = matriculaService.actualizarCalificacion(matriculaId, calificacion);
        return ResponseEntity.ok(updatedMatricula);
    }
    
    @PutMapping("/{matriculaId}/retirar")
    public ResponseEntity<String> retirarMatricula(@PathVariable Long matriculaId) {
        matriculaService.retirarMatricula(matriculaId);
        return ResponseEntity.ok("Matrícula retirada exitosamente");
    }
}
