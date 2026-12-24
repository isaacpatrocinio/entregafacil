package br.com.isaacpatrocinio.entregafacil.dominio.pedido;

import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends
        JpaRepository<PedidoEntity, Long> {
    boolean existsByEmpresaIdAndCodigo(Long empresaId, String codigo);
}