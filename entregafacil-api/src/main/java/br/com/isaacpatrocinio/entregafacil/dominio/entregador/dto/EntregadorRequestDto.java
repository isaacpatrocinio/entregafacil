package br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto;

import br.com.isaacpatrocinio.entregafacil.dominio.entregador.model.TipoVeiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EntregadorRequestDto(
        @NotBlank(message = "Nome é obrigatório")
        String nome,
        String telefone,
        @NotNull(message = "Veículo é obrigatório")
        TipoVeiculo veiculo
) {
}
