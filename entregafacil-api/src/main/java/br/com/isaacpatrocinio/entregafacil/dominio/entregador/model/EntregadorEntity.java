package br.com.isaacpatrocinio.entregafacil.dominio.entregador.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "entregadores")
public class EntregadorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column
    private String telefone;
    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TipoVeiculo veiculo;
    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private StatusEntregador status;
    @Column
    private Double latitude;
    @Column
    private Double longitude;
}
