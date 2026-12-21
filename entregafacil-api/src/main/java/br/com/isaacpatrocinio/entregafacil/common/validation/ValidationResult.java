package br.com.isaacpatrocinio.entregafacil.common.validation;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

    private List<CampoInvalido> camposInvalidos;

    private ValidationResult(List<CampoInvalido> camposInvalidos) {
        this.camposInvalidos = camposInvalidos;
    }

    public static ValidationResult obter() {
        return new ValidationResult(new ArrayList<>());
    }

    public boolean isInvalido() {
        return !this.camposInvalidos.isEmpty();
    }

    public void add(CampoInvalido campoInvalido) {
        this.camposInvalidos.add(campoInvalido);
    }

    public List<CampoInvalido> getCamposInvalidos() {
        return camposInvalidos;
    }
}
