package br.com.fiapbank.application;

import br.com.fiapbank.model.entidades.Cliente;
import br.com.fiapbank.model.entidades.Conta;
import br.com.fiapbank.model.entidades.ContaCorrente;
import br.com.fiapbank.model.entidades.ContaPoupanca;
import br.com.fiapbank.model.valueobjects.ContaAcesso;

public class ContaFactory {

    public static Conta criarContaCorrente(
            Cliente cliente,
            ContaAcesso acesso
    ) {

        return new ContaCorrente(
                cliente,
                acesso
        );
    }

    public static Conta criarContaPoupanca(
            Cliente cliente,
            ContaAcesso acesso
    ) {

        return new ContaPoupanca(
                cliente,
                acesso
        );
    }
}