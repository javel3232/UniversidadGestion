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
public class Profesor {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private Area area;
    private List<Curso> cursos;
}
