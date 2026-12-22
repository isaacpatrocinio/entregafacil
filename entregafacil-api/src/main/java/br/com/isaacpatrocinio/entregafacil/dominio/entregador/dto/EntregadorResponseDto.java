package br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto;

import br.com.isaacpatrocinio.entregafacil.dominio.entregador.model.StatusEntregador;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.model.TipoVeiculo;

public record EntregadorResponseDto(
    Long id,
    String nome,
    String telefone,
    TipoVeiculo veiculo,
    StatusEntregador status,
    Double latitude,
    Double longitude
) {
}
