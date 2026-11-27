package br.com.unisal.kevin.concessionaria.controller;

import br.com.unisal.kevin.concessionaria.domain.Carro;
import br.com.unisal.kevin.concessionaria.dto.CarroRequestDto;
import br.com.unisal.kevin.concessionaria.exceptions.NaoEncontradoException;
import br.com.unisal.kevin.concessionaria.mappers.CarroMapper;
import br.com.unisal.kevin.concessionaria.repository.CarroRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/carros")
@RequiredArgsConstructor
public class CarroController {

    private final CarroRepository carroRepository;

    @GetMapping
    public ResponseEntity<List<Carro>> buscarTodos() {
        return ResponseEntity.ok(carroRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carro> buscarPorId(@PathVariable Long id) {
        var carroEncontrado = encontrarCarro(id);
        return ResponseEntity.ok(carroEncontrado);
    }

    @PostMapping
    public ResponseEntity<Carro> salvar(@Valid @RequestBody CarroRequestDto dto) {
        var carro = CarroMapper.paraEntidade(dto);
        var carroSalvo = carroRepository.save(carro);

        URI uriLocation = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(carroSalvo.getId())
                .toUri();

        return ResponseEntity.created(uriLocation).body(carroSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable Long id, @Valid @RequestBody CarroRequestDto dto) {
        encontrarCarro(id);

        var carro = CarroMapper.paraEntidade(dto);
        carro.setId(id);

        carroRepository.save(carro);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPorId(@PathVariable Long id) {
        carroRepository.findById(id).ifPresent(carroRepository::delete);
        return ResponseEntity.noContent().build();
    }

    private Carro encontrarCarro(Long id) {
        return carroRepository.findById(id)
                .orElseThrow( () -> new NaoEncontradoException("Carro não encontrado") );
    }

}
