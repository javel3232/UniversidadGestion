package com.example.universidad.application.mappers;

import com.example.universidad.application.dtos.CursoDto;
import com.example.universidad.domain.entities.Curso;
import com.example.universidad.infrastructure.entities.CursoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProfesorMapper.class, CarreraMapper.class})
public interface CursoMapper {
    
    @Mapping(source = "profesor.id", target = "profesorId")
    @Mapping(source = "profesor.nombre", target = "profesorNombre")
    @Mapping(source = "carrera.id", target = "carreraId")
    @Mapping(source = "carrera.nombre", target = "carreraNombre")
    CursoDto toDto(Curso curso);
    
    @Mapping(source = "profesorId", target = "profesor.id")
    @Mapping(source = "carreraId", target = "carrera.id")
    @Mapping(target = "matriculas", ignore = true)
    Curso toDomain(CursoDto cursoDto);
    
    @Mapping(target = "matriculas", ignore = true)
    Curso toDomain(CursoEntity cursoEntity);
    
    @Mapping(target = "matriculas", ignore = true)
    CursoEntity toEntity(Curso curso);
    
    List<CursoDto> toDtoList(List<Curso> cursos);
    List<Curso> toDomainList(List<CursoEntity> cursoEntities);
}
