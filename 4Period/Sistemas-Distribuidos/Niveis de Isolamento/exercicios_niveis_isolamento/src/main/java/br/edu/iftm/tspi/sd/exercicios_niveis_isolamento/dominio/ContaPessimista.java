package br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_conta_pessimista")
public class ContaPessimista {

    @Id
    @Column(name = "num_conta")
    private String numeroConta;

    @Column(name = "vlr_saldo", nullable = false)
    private Integer saldo;

    public ContaPessimista() {
    }

    public ContaPessimista(String numeroConta, Integer saldo) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public Integer getSaldo() {
        return saldo;
    }

    public void setSaldo(Integer saldo) {
        this.saldo = saldo;
    }
}
