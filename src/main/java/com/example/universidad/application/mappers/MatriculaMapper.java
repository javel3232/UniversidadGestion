package com.example.universidad.application.mappers;

import com.example.universidad.application.dtos.MatriculaDto;
import com.example.universidad.domain.entities.Matricula;
import com.example.universidad.infrastructure.entities.MatriculaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EstudianteMapper.class, CursoMapper.class})
public interface MatriculaMapper {
    
    @Mapping(source = "estudiante.id", target = "estudianteId")
    @Mapping(source = "estudiante.nombre", target = "estudianteNombre")
    @Mapping(source = "estudiante.numeroEstudiante", target = "estudianteNumero")
    @Mapping(source = "curso.id", target = "cursoId")
    @Mapping(source = "curso.nombre", target = "cursoNombre")
    @Mapping(source = "curso.codigo", target = "cursoCodigo")
    MatriculaDto toDto(Matricula matricula);
    
    @Mapping(source = "estudianteId", target = "estudiante.id")
    @Mapping(source = "cursoId", target = "curso.id")
    Matricula toDomain(MatriculaDto matriculaDto);
    
    Matricula toDomain(MatriculaEntity matriculaEntity);
    
    MatriculaEntity toEntity(Matricula matricula);
    
    List<MatriculaDto> toDtoList(List<Matricula> matriculas);
    List<Matricula> toDomainList(List<MatriculaEntity> matriculaEntities);
}
