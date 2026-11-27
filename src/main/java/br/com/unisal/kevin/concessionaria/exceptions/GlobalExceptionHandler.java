package br.com.unisal.kevin.concessionaria.exceptions;

import br.com.unisal.kevin.concessionaria.dto.ErroResponseDto;
import br.com.unisal.kevin.concessionaria.dto.ErroCampoDto;
import br.com.unisal.kevin.concessionaria.dto.ErroValidacaoResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NaoEncontradoException.class)
    public ResponseEntity<ErroResponseDto> handleNotFound(NaoEncontradoException exception, HttpServletRequest request) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        new ErroResponseDto(
                                LocalDateTime.now(),
                                HttpStatus.NOT_FOUND.value(),
                                "NOT_FOUND",
                                exception.getMessage()
                        )
                );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroValidacaoResponseDto> handleValidation(MethodArgumentNotValidException exception, HttpServletRequest request) {
        List<ErroCampoDto> camposErrados = exception.getBindingResult().getFieldErrors().stream()
                .map(erro -> new ErroCampoDto(
                        erro.getField(),
                        erro.getDefaultMessage())
                ).toList();

        return ResponseEntity
                .badRequest()
                .body(
                        new ErroValidacaoResponseDto(
                                LocalDateTime.now(),
                                exception.getStatusCode().value(),
                                "VALIDATION_ERROR",
                                "Campos inválidos",
                                camposErrados
                        )
                );
    }

}
