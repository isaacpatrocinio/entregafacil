package br.com.isaacpatrocinio.entregafacil.infra.handlers;

import br.com.isaacpatrocinio.entregafacil.common.exceptions.ValidationException;
import br.com.isaacpatrocinio.entregafacil.common.validation.CampoInvalido;
import br.com.isaacpatrocinio.entregafacil.common.validation.ErrorResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.exc.InvalidFormatException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            ValidationException e
    ) {
        var status = HttpStatus.UNPROCESSABLE_CONTENT;
        var response = new ErrorResponse(LocalDateTime.now(), status.value(), e.getMessage(), e.getCamposInvalidos());

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e
    ) {
        var status = HttpStatus.UNPROCESSABLE_CONTENT;
        var campos = e.getFieldErrors()
                .stream()
                .map(erro -> new CampoInvalido(erro.getField(), erro.getDefaultMessage())).toList();
        var response = new ErrorResponse(LocalDateTime.now(), status.value(), "Dados inválidos.", campos);
        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolationException(
            DataIntegrityViolationException e
    ) {
        var status = HttpStatus.CONFLICT;
        var response = new ErrorResponse(LocalDateTime.now(), status.value(), "Conflito com dados já existentes", null);
        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(
            HttpMessageNotReadableException e
    ) {
        var status = HttpStatus.UNPROCESSABLE_CONTENT;
        var campos = new ArrayList<CampoInvalido>();
        if (e.getCause() instanceof InvalidFormatException invalidException) {
            var campo = invalidException.getPath().getFirst().getPropertyName();
            var valoresValidos = Arrays.stream(invalidException.getTargetType().getEnumConstants())
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));
            campos.add(new CampoInvalido(campo, "Valor inválido. Valores aceitos: " + valoresValidos));
        }
        var response = new ErrorResponse(LocalDateTime.now(), status.value(), "Formato inválido.", campos);
        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<ErrorResponse> handlePropertyReferenceException(
            PropertyReferenceException e
    ) {
        var status = HttpStatus.UNPROCESSABLE_CONTENT;
        var campos = List.of(new CampoInvalido("sort", "Campo de ordenação inválido: " + e.getPropertyName()));
        var response = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                "Dados inválidos enviados como parâmetro.",
                campos
        );

        return ResponseEntity.status(status).body(response);
    }
}
