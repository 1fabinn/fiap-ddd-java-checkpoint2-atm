package br.com.fiap.bank.infrastructure;

import br.com.fiap.bank.model.Cliente;
import br.com.fiap.bank.model.Conta;
import br.com.fiap.bank.model.ContaAcesso;
import br.com.fiap.bank.model.ContaFactory;

public class ContaRepository {

    private static ContaRepository instance;

    private Conta conta;

    private ContaRepository() {

        Cliente cliente = new Cliente(
                "Fabinho Silva"
        );

        ContaAcesso acesso = new ContaAcesso(
                "1234"
        );

        this.conta = ContaFactory.criarConta(
                "CORRENTE",
                cliente,
                acesso
        );
    }

    public static ContaRepository getInstance() {

        if (instance == null) {
            instance = new ContaRepository();
        }

        return instance;
    }

    public Conta buscarConta() {
        return conta;
    }
}
