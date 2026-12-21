package br.com.isaacpatrocinio.entregafacil.dominio.empresa.mapper;

import br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto.EmpresaRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto.EmpresaResponseDto;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.model.EmpresaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmpresaMapper {
    EmpresaResponseDto toResponseDto(EmpresaEntity entity);

    EmpresaEntity toEntity(EmpresaRequestDto requestDto);
}