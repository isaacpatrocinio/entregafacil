package br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto;

import br.com.isaacpatrocinio.entregafacil.dominio.endereco.Endereco;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmpresaRequestDto(
        @NotBlank(message = "O nome é obrigatório.")
        String nome,
        @NotBlank(message = "O cnpj é obrigatório.")
        String cnpj,
        String email,
        String telefone,
        boolean ativa,
        @NotNull(message = "O endereço é obrigatório.")
        Endereco endereco
) {
}