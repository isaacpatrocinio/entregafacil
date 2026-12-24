package br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto;

import br.com.isaacpatrocinio.entregafacil.dominio.endereco.Endereco;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.FormaPagamento;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.StatusPedido;

import java.math.BigDecimal;
import java.time.Instant;

public record PedidoResponseDto(
    Long id,
    String codigo,
    Long empresaId,
    Long entregadorId,
    String clienteNome,
    String clienteTelefone,
    Endereco enderecoEntrega,
    BigDecimal valor,
    StatusPedido status,
    FormaPagamento formaPagamento,
    Instant criadoEm,
    Instant atualizadoEm
) {
}
