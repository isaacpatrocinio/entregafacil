package br.com.isaacpatrocinio.entregafacil.dominio.pedido;

import br.com.isaacpatrocinio.entregafacil.common.validation.CampoInvalido;
import br.com.isaacpatrocinio.entregafacil.common.validation.ValidationResult;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.PedidoEntity;
import org.springframework.stereotype.Component;

@Component
public class PedidoValidator {
    private final PedidoRepository repository;

    public PedidoValidator(PedidoRepository repository) {
        this.repository = repository;
    }

    public ValidationResult validar(PedidoEntity entity) {
        ValidationResult result = ValidationResult.obter();
        if(repository.existsByEmpresaIdAndCodigo(entity.getEmpresa().getId(), entity.getCodigo())) {
            result.add(new CampoInvalido("codigo",
                    "Já existe um pedido com o código " + entity.getCodigo() + " nesta empresa."));
        }

        return result;
    }
}