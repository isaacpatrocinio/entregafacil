package br.com.isaacpatrocinio.entregafacil.common.exceptions;

import br.com.isaacpatrocinio.entregafacil.common.validation.CampoInvalido;

import java.util.List;

public class ValidationException extends RuntimeException {

    private List<CampoInvalido> camposInvalidos;

    public ValidationException(List<CampoInvalido> camposInvalidos) {
        super("Dados inválidos.");
        this.camposInvalidos = camposInvalidos;
    }

    public List<CampoInvalido> getCamposInvalidos() {
        return camposInvalidos;
    }
}
