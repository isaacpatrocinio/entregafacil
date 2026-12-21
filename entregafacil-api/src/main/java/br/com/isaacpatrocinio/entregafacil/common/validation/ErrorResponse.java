package br.com.isaacpatrocinio.entregafacil.common.validation;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String erro,
        Object detalhes
) {
}
