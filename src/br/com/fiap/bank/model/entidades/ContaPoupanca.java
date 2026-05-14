package br.com.fiapbank.model.entidades;

import br.com.fiapbank.model.valueobjects.ContaAcesso;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(
            Cliente cliente,
            ContaAcesso contaAcesso
    ) {

        super(cliente, contaAcesso);
    }

    @Override
    protected void aplicarRegraDeTaxa() {

    }

    @Override
    protected BigDecimal obterTaxaSaque() {

        return BigDecimal.ZERO;
    }
}