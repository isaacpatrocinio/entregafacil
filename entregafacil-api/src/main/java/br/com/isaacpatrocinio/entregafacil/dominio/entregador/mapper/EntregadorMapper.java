package br.com.isaacpatrocinio.entregafacil.dominio.entregador.mapper;

import br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto.EntregadorRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto.EntregadorResponseDto;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.model.EntregadorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EntregadorMapper {
    EntregadorResponseDto toResponseDto(EntregadorEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "longitude", ignore = true)
    @Mapping(target = "latitude", ignore = true)
    EntregadorEntity toEntity(EntregadorRequestDto requestDto);
}