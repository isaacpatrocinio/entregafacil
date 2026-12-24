package br.com.isaacpatrocinio.entregafacil.dominio.pedido.model;

public enum FormaPagamento {
    CARTAO_MAQUINA(true),
    DINHEIRO(true),
    PIX(false),
    CARTAO_ONLINE(false);

    private final boolean exigeRetorno;

    FormaPagamento(boolean exigeRetorno) {
        this.exigeRetorno = exigeRetorno;
    }

    public boolean exigeRetorno() {
        return exigeRetorno;
    }
}