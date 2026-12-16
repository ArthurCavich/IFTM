package br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.service;

import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio.ContaOtimista;
import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.repositorio.ContaOtimistaRepositorio;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContaOtimistaService {

    public static final String NUMERO_CONTA = "35451-2";
    private final ContaOtimistaRepositorio repositorio;

    public ContaOtimistaService(ContaOtimistaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Transactional
    public ContaOtimista depositar(Integer valor) {
        ContaOtimista conta = repositorio.findById(NUMERO_CONTA)
                .orElseThrow(() -> new EntityNotFoundException("Conta otimista nao encontrada"));

        aguardarConcorrencia();
        conta.setSaldo(conta.getSaldo() + valor);
        return repositorio.save(conta);
    }

    @Transactional
    public ContaOtimista retirar(Integer valor) {
        ContaOtimista conta = repositorio.findById(NUMERO_CONTA)
                .orElseThrow(() -> new EntityNotFoundException("Conta otimista nao encontrada"));

        aguardarConcorrencia();
        conta.setSaldo(conta.getSaldo() - valor);
        return repositorio.save(conta);
    }

    @Transactional
    public ContaOtimista sacar(Integer valor) {
        return retirar(valor);
    }

    public void aguardarConcorrencia() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Operacao otimista interrompida", exception);
        }
    }
}
