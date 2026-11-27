package br.com.unisal.kevin.concessionaria.dto;

public record ErroCampoDto(
        String campo,
        String mensagem
) {
}
