package br.com.unisal.kevin.concessionaria.repository;

import br.com.unisal.kevin.concessionaria.domain.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarroRepository extends JpaRepository<Carro, Long> {
}
