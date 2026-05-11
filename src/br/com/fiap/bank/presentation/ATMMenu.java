package br.com.fiap.bank.presentation;

import br.com.fiap.bank.model.Conta;
import br.com.fiap.bank.model.Dinheiro;
import br.com.fiap.bank.model.Movimentacao;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ATMMenu {

    private Scanner scanner;

    public ATMMenu() {
        this.scanner = new Scanner(System.in);
    }

    public void exibir(Conta conta) {

        System.out.println("===== FIAP BANK ATM =====");

        System.out.print("Digite sua senha: ");

        String senha = scanner.nextLine();

        if (!conta.autenticar(senha)) {

            System.out.println("Senha inválida.");
            return;
        }

        Boolean executando = true;

        while (executando) {

            exibirMenu();

            String opcao = scanner.nextLine();

            try {

                switch (opcao) {

                    case "1":
                        consultarSaldo(conta);
                        break;

                    case "2":
                        fazerDeposito(conta);
                        break;

                    case "3":
                        fazerSaque(conta);
                        break;

                    case "4":
                        exibirHistorico(conta);
                        break;

                    case "5":
                        executando = false;

                        System.out.println(
                                "Encerrando sistema..."
                        );
                        break;

                    default:
                        System.out.println(
                                "Opção inválida."
                        );
                }

            } catch (Exception exception) {

                System.out.println(
                        exception.getMessage()
                );
            }
        }
    }

    private void exibirMenu() {

        System.out.println();
        System.out.println("[1] Consultar Saldo");
        System.out.println("[2] Fazer Depósito");
        System.out.println("[3] Fazer Saque");
        System.out.println("[4] Histórico de Movimentações");
        System.out.println("[5] Sair");

        System.out.print("Escolha uma opção: ");
    }

    private void consultarSaldo(Conta conta) {

        System.out.println(
                "Saldo atual: " + conta.getSaldo()
        );
    }

    private void fazerDeposito(Conta conta) {

        System.out.print(
                "Digite o valor do depósito: "
        );

        String valorDigitado =
                scanner.nextLine();

        Dinheiro valor = new Dinheiro(
                new BigDecimal(valorDigitado)
        );

        conta.depositar(valor);

        System.out.println(
                "Depósito realizado com sucesso."
        );
    }

    private void fazerSaque(Conta conta) {

        System.out.print(
                "Digite o valor do saque: "
        );

        String valorDigitado =
                scanner.nextLine();

        Dinheiro valor = new Dinheiro(
                new BigDecimal(valorDigitado)
        );

        conta.realizarSaque(valor);

        System.out.println(
                "Saque realizado com sucesso."
        );
    }

    private void exibirHistorico(Conta conta) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd/MM/yyyy HH:mm:ss"
                );

        System.out.println();
        System.out.println(
                "===== HISTÓRICO ====="
        );

        for (Movimentacao movimentacao
                : conta.getHistorico()) {

            System.out.println(

                    movimentacao
                            .getDataHora()
                            .format(formatter)

                            + " | "

                            + movimentacao.getTipo()

                            + " | "

                            + movimentacao.getValor()
            );
        }
    }
}
