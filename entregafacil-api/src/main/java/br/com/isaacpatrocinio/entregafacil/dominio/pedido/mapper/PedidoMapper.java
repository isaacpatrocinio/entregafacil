package br.com.isaacpatrocinio.entregafacil.dominio.pedido.mapper;

import br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto.PedidoRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto.PedidoResponseDto;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.PedidoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PedidoMapper {
    @Mapping(target = "empresaId", source = "empresa.id")
    @Mapping(target = "entregadorId", source = "entregador.id")
    PedidoResponseDto toResponseDto(PedidoEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "empresa", ignore = true)
    @Mapping(target = "entregador", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    @Mapping(target = "status", ignore = true)
    PedidoEntity toEntity(PedidoRequestDto dto);
}
