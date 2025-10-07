package com.example.universidad.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Matricula {
    private Long id;
    private Estudiante estudiante;
    private Curso curso;
    private LocalDate fechaMatricula;
    private String estado; 
    private Double calificacion;
    private String observaciones;
}
