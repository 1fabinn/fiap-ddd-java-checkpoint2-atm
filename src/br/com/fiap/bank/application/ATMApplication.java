package br.com.fiap.bank.application;

import br.com.fiap.bank.infrastructure.ContaRepository;
import br.com.fiap.bank.model.Conta;
import br.com.fiap.bank.presentation.ATMMenu;

public class ATMApplication {

    public void iniciar() {

        Conta conta = ContaRepository
                .getInstance()
                .buscarConta();

        ATMMenu menu = new ATMMenu();

        menu.exibir(conta);
    }
}
