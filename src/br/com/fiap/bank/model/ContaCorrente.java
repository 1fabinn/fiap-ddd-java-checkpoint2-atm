package br.com.fiap.bank.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {

    public ContaCorrente(
            Cliente cliente,
            ContaAcesso contaAcesso
    ) {

        super(cliente, contaAcesso);
    }

    @Override
    protected void aplicarRegraDeTaxa() {

        Dinheiro taxa = new Dinheiro(
                new BigDecimal("5.00")
        );

        descontarTaxa(taxa);
    }
}
