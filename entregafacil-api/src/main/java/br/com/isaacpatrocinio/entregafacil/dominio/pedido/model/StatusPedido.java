package br.com.isaacpatrocinio.entregafacil.dominio.pedido.model;

public enum StatusPedido {
    RECEBIDO,
    DESPACHADO,
    ACEITO,
    NA_ORIGEM,
    EM_ROTA,
    NO_DESTINO,
    RETORNANDO,
    FINALIZADO,
    CANCELADO
}