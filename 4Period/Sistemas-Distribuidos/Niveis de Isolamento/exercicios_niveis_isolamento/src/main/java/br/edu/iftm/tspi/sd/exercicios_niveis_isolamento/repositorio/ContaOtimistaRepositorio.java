package br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.repositorio;

import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio.ContaOtimista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaOtimistaRepositorio extends JpaRepository<ContaOtimista, String> {
}
