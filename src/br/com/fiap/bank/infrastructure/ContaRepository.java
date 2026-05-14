package br.com.fiapbank.infrastructure;

import br.com.fiapbank.model.entidades.Conta;

public class ContaRepository {

    private static ContaRepository instancia;

    private Conta conta;

    private ContaRepository() {

    }

    public static ContaRepository getInstance() {

        if (instancia == null) {

            instancia =
                    new ContaRepository();
        }

        return instancia;
    }

    public void salvar(Conta conta) {

        this.conta = conta;
    }

    public Conta obterConta() {

        return conta;
    }
}