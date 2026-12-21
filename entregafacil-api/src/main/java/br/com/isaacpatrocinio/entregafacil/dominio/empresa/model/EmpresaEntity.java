package br.com.isaacpatrocinio.entregafacil.dominio.empresa.model;

import br.com.isaacpatrocinio.entregafacil.dominio.endereco.Endereco;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "empresas")
public class EmpresaEntity {
    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String nome;
    @Column(nullable = false, unique = true)
    private String cnpj;
    @Column
    private String email;
    @Column
    private String telefone;
    @Column(nullable = false)
    private boolean ativa;
    @Embedded
    private Endereco endereco;
}