package br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto;

import br.com.isaacpatrocinio.entregafacil.dominio.endereco.Endereco;

public record EmpresaResponseDto(
        Long id,
        String nome,
        String cnpj,
        String email,
        String telefone,
        boolean ativa,
        Endereco endereco
) {
}