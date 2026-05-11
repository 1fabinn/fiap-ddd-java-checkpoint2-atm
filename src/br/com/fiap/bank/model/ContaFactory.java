package br.com.fiap.bank.model;

public class ContaFactory {

    public static Conta criarConta(
            String tipoConta,
            Cliente cliente,
            ContaAcesso contaAcesso
    ) {

        if (tipoConta.equalsIgnoreCase("CORRENTE")) {

            return new ContaCorrente(
                    cliente,
                    contaAcesso
            );
        }

        return new ContaPoupanca(
                cliente,
                contaAcesso
        );
    }
}
