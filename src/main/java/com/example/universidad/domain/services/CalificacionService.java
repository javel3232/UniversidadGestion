package com.example.universidad.domain.services;

import com.example.universidad.domain.entities.Estudiante;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalificacionService {
    
    public double calcularPromedioPonderado(Estudiante estudiante) {
        
        return estudiante.getMatriculas().stream()
            .filter(matricula -> matricula.getCalificacion() != null)
            .mapToDouble(matricula -> matricula.getCurso().getCreditos() * matricula.getCalificacion())
            .sum() / estudiante.getMatriculas().stream()
            .filter(matricula -> matricula.getCalificacion() != null)
            .mapToInt(matricula -> matricula.getCurso().getCreditos())
            .sum();
    }
    
    public boolean puedeGraduarse(Estudiante estudiante) {
        return calcularPromedioPonderado(estudiante) >= 3.0 
            && completoTodosLosCursos(estudiante);
    }
    
    
    
    private boolean completoTodosLosCursos(Estudiante estudiante) {
        
        return estudiante.getMatriculas().stream()
            .allMatch(matricula -> "COMPLETADA".equals(matricula.getEstado()));
    }
}
