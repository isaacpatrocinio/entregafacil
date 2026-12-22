package br.com.isaacpatrocinio.entregafacil.dominio.entregador;

import br.com.isaacpatrocinio.entregafacil.dominio.entregador.model.EntregadorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntregadorRepository extends
        JpaRepository<EntregadorEntity, Long> {
}
