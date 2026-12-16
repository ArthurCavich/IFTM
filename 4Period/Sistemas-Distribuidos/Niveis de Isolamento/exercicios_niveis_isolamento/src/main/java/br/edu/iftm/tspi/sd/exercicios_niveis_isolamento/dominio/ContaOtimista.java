package br.edu.iftm.tspi.sd.exercicios_niveis_isolamento.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "tb_conta_otimista")
public class ContaOtimista {

    @Id
    @Column(name = "num_conta")
    private String numeroConta;

    @Column(name = "vlr_saldo", nullable = false)
    private Integer saldo;

    @Version
    @Column(name = "cod_versao", nullable = false)
    private Integer versao;

    public ContaOtimista() {
    }

    public ContaOtimista(String numeroConta, Integer saldo) {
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

    public Integer getVersao() {
        return versao;
    }

    public void setVersao(Integer versao) {
        this.versao = versao;
    }
}
