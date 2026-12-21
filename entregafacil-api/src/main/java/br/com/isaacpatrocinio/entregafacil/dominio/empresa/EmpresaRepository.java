package br.com.isaacpatrocinio.entregafacil.dominio.empresa;

import br.com.isaacpatrocinio.entregafacil.dominio.empresa.model.EmpresaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends
        JpaRepository<EmpresaEntity, Long> {
    boolean existsByCnpj(String cnpj);
}