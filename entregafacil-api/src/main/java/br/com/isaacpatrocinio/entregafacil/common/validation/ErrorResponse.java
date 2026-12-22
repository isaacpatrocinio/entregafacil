package br.com.isaacpatrocinio.entregafacil.common.validation;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String erro,
        List<CampoInvalido> detalhes
) {
    public ErrorResponse {
        detalhes = detalhes == null ? List.of() : detalhes;
    }
}
