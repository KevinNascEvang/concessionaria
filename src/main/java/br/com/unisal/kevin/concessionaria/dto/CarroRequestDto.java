package br.com.unisal.kevin.concessionaria.dto;

import jakarta.validation.constraints.*;

public record CarroRequestDto(

        @NotBlank(message = "Campo obrigatório")
        @Size(min = 2, max = 50, message = "Deve ter entre 2 e 50 caracteres")
        String marca,

        @NotBlank(message = "Campo obrigatório")
        @Size(min = 2, max = 50, message = "Deve ter entre 2 e 50 caracteres")
        String modelo,

        @NotNull(message = "Campo obrigatório")
        @Positive(message = "Não pode ser negativo")
        Integer anoFabricacao,

        @NotNull(message = "Campo obrigatório")
        @Positive(message = "Não pode ser negativo")
        Integer anoModelo,

        @NotBlank(message = "Campo obrigatório")
        @Size(min = 2, max = 50, message = "Deve ter entre 2 e 50 caracteres")
        String motorizacao
) {
}
