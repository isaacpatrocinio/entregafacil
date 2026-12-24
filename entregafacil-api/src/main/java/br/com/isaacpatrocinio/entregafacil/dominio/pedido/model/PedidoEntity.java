package br.com.isaacpatrocinio.entregafacil.dominio.pedido.model;

import br.com.isaacpatrocinio.entregafacil.dominio.empresa.model.EmpresaEntity;
import br.com.isaacpatrocinio.entregafacil.dominio.endereco.Endereco;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.model.EntregadorEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "pedidos")
public class PedidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String codigo;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "empresa_id", nullable = false)
    private EmpresaEntity empresa;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entregador_id")
    private EntregadorEntity entregador;
    @Column
    private String clienteNome;
    @Column
    private String clienteTelefone;
    @Embedded
    private Endereco enderecoEntrega;
    @Column(precision = 18, scale = 2)
    private BigDecimal valor;
    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private StatusPedido status;
    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private FormaPagamento formaPagamento;
    @Column
    private Instant criadoEm;
    @Column
    private Instant atualizadoEm;
}
