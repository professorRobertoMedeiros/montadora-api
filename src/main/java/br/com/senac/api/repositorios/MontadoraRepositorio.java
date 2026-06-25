package br.com.senac.api.repositorios;

import br.com.senac.api.entidades.Montadora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MontadoraRepositorio extends JpaRepository<Montadora, Long> {
}
