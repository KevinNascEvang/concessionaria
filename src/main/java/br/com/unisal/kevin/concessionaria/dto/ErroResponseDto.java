package br.com.unisal.kevin.concessionaria.dto;

import java.time.LocalDateTime;

public record ErroResponseDto(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem
) {
}
