package br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.service;

import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio.ContaPessimista;
import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.repositorio.ContaPessimistaRepositorio;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContaPessimistaService {

    public static final String NUMERO_CONTA = "35451-2";
    private final ContaPessimistaRepositorio repositorio;

    public ContaPessimistaService(ContaPessimistaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Transactional
    public ContaPessimista depositar(Integer valor) {
        ContaPessimista conta = repositorio.findByNumeroConta(NUMERO_CONTA)
                .orElseThrow(() -> new EntityNotFoundException("Conta pessimista nao encontrada"));

        aguardarConcorrencia();
        conta.setSaldo(conta.getSaldo() + valor);
        return repositorio.save(conta);
    }

    @Transactional
    public ContaPessimista retirar(Integer valor) {
        ContaPessimista conta = repositorio.findByNumeroConta(NUMERO_CONTA)
                .orElseThrow(() -> new EntityNotFoundException("Conta pessimista nao encontrada"));

        aguardarConcorrencia();
        conta.setSaldo(conta.getSaldo() - valor);
        return repositorio.save(conta);
    }

    @Transactional
    public ContaPessimista sacar(Integer valor) {
        return retirar(valor);
    }

    public void aguardarConcorrencia() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Operacao pessimista interrompida", exception);
        }
    }
}
