package br.com.unisal.kevin.concessionaria.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErroValidacaoResponseDto(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        List<ErroCampoDto> erros
) {
}
