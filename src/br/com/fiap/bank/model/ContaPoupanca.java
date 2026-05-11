package br.com.fiap.bank.model;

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

        // Conta poupança não possui taxa
    }

    public void aplicarRendimento() {

        Dinheiro rendimento = new Dinheiro(
                new BigDecimal("10.00")
        );

        registrarRendimento(rendimento);
    }
}