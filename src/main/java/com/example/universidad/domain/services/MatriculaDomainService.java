package com.example.universidad.domain.services;

import com.example.universidad.domain.entities.Curso;
import com.example.universidad.domain.entities.Estudiante;
import org.springframework.stereotype.Service;

@Service
public class MatriculaDomainService {
    
    public boolean puedeMatricularse(Estudiante estudiante, Curso curso) {
        
        return validarPrerequisitos(estudiante, curso) 
            && validarCapacidad(curso)
            && validarHorarios(estudiante, curso);
    }
    
    private boolean validarPrerequisitos(Estudiante estudiante, Curso curso) {
        
        return true;
    }
    
    private boolean validarCapacidad(Curso curso) {
        
        return true;
    }
    
    private boolean validarHorarios(Estudiante estudiante, Curso curso) {
        
        return true;
    }
}
