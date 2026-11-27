package br.com.unisal.kevin.concessionaria.mappers;

import br.com.unisal.kevin.concessionaria.domain.Carro;
import br.com.unisal.kevin.concessionaria.dto.CarroRequestDto;
import org.springframework.stereotype.Component;

@Component
public class CarroMapper {

    public static Carro paraEntidade(CarroRequestDto dto) {
        return new Carro(
                null,
                dto.marca(),
                dto.modelo(),
                dto.anoFabricacao(),
                dto.anoModelo(),
                dto.motorizacao()
        );
    }

}
