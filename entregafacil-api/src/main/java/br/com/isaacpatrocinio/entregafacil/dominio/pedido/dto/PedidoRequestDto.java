package br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto;

import br.com.isaacpatrocinio.entregafacil.dominio.endereco.Endereco;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.FormaPagamento;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PedidoRequestDto(
        @NotNull Long empresaId,
        @NotBlank @Size(max = 50) String codigo,
        @NotBlank String clienteNome,
        String clienteTelefone,
        @NotNull @Valid Endereco enderecoEntrega,
        @NotNull @DecimalMin("0.00") BigDecimal valor,
        @NotNull FormaPagamento formaPagamento
) {
}
