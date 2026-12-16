package br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.repositorio;

import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio.ContaPessimista;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

public interface ContaPessimistaRepositorio extends JpaRepository<ContaPessimista, String> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<ContaPessimista> findByNumeroConta(String numeroConta);
}
