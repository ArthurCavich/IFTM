package br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.controller;

import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio.ContaOtimista;
import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio.ContaPessimista;
import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dto.ContaRequest;
import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.service.ContaOtimistaService;
import br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.service.ContaPessimistaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/conta")
public class ContaController {

    private final ContaOtimistaService contaOtimistaService;
    private final ContaPessimistaService contaPessimistaService;

    public ContaController(ContaOtimistaService contaOtimistaService,
                           ContaPessimistaService contaPessimistaService) {
        this.contaOtimistaService = contaOtimistaService;
        this.contaPessimistaService = contaPessimistaService;
    }

    @PostMapping({"/otimista/depositar", "/otimista/deposito"})
    public ContaOtimista depositarOtimista(@RequestBody ContaRequest request) {
        return contaOtimistaService.depositar(converterValor(request));
    }

    @PostMapping({"/otimista/retirar", "/otimista/retirada", "/otimista/saque", "/otimista/sacar"})
    public ContaOtimista retirarOtimista(@RequestBody ContaRequest request) {
        return contaOtimistaService.retirar(converterValor(request));
    }

    @PostMapping({"/pessimista/depositar", "/pessimista/deposito"})
    public ContaPessimista depositarPessimista(@RequestBody ContaRequest request) {
        return contaPessimistaService.depositar(converterValor(request));
    }

    @PostMapping({"/pessimista/retirar", "/pessimista/retirada", "/pessimista/saque", "/pessimista/sacar"})
    public ContaPessimista retirarPessimista(@RequestBody ContaRequest request) {
        return contaPessimistaService.retirar(converterValor(request));
    }

    private Integer converterValor(ContaRequest request) {
        if (request == null || request.getValor() == null) {
            throw new IllegalArgumentException("Informe o campo valor");
        }
        return request.getValor().intValue();
    }
}
