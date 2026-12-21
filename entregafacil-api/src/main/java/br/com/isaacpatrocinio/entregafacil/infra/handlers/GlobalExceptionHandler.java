package br.com.isaacpatrocinio.entregafacil.infra.handlers;

import br.com.isaacpatrocinio.entregafacil.common.exceptions.ValidationException;
import br.com.isaacpatrocinio.entregafacil.common.validation.CampoInvalido;
import br.com.isaacpatrocinio.entregafacil.common.validation.ErrorResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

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
        var campos = e.getFieldErrors().stream().map(erro -> new CampoInvalido(erro.getField(), erro.getDefaultMessage()));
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
}
