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
public class Curso {
    private Long id;
    private String nombre;
    private String codigo;
    private String descripcion;
    private Integer creditos;
    private Integer semestre;
    private Profesor profesor;
    private Carrera carrera;
    private List<Matricula> matriculas;
}
