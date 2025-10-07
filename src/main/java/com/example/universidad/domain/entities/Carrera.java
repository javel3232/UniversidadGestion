package com.example.universidad.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Carrera {
    private Long id;
    private String nombre;
    private String descripcion;
    private Integer duracionSemestres;
    private List<Curso> cursos;
    private List<Estudiante> estudiantes;
}
