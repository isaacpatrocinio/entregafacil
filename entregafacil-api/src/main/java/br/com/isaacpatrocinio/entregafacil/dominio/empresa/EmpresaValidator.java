package br.com.isaacpatrocinio.entregafacil.dominio.empresa;

import br.com.isaacpatrocinio.entregafacil.common.validation.CampoInvalido;
import br.com.isaacpatrocinio.entregafacil.common.validation.ValidationResult;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.model.EmpresaEntity;
import org.springframework.stereotype.Component;

@Component
public class EmpresaValidator {

    private final EmpresaRepository repository;

    public EmpresaValidator(EmpresaRepository repository) {
        this.repository = repository;
    }

    public ValidationResult validar(EmpresaEntity entity) {
        var result = ValidationResult.obter();
        if (repository.existsByCnpj(entity.getCnpj())) {
            result.add(new CampoInvalido("cnpj", "Já existe uma empresa cadastrada com o CNPJ " + entity.getCnpj()));
        }

        return result;
    }
}
