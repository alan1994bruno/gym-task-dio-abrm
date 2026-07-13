package com.dio.task.gym.exception;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ReceiverException {
    // --- CAPTURA 1: Erros de Validação ---
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> catchValidation(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();


            String errorMessage = error.getDefaultMessage();

            // Adiciona no mapa de erros
            errors.put(fieldName, errorMessage);
        });
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(errors);
    }

    // --- CAPTURA 2: Erros de dados inexistente ---
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> catchNotFoundEntity(EntityNotFoundException erro) {
        Map<String, String> response = new HashMap<>();
        response.put("status", "404");
        response.put("erro", "Não existe esse recurso no sistema!");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    // --- CAPTURA 3: Erro Genérico de Servidor (O famoso Catch-All) ---
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> catchAllError(Exception erro) {

        Map<String, String> response = new HashMap<>();
        response.put("status", "500");
        response.put("erro", "Erro Interno no servidor");
        response.put("mensagem", "Ocorreu um erro inesperado. Tente novamente mais tarde.");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
