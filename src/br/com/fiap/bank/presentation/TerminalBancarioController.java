package br.com.fiapbank.presentation;

import br.com.fiapbank.application.ContaFactory;
import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.model.entidades.Cliente;
import br.com.fiapbank.model.entidades.Conta;
import br.com.fiapbank.model.entidades.Movimentacao;
import br.com.fiapbank.model.valueobjects.ContaAcesso;
import br.com.fiapbank.model.valueobjects.Dinheiro;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TerminalBancarioController {

    private Scanner scanner =
            new Scanner(System.in);

    public void iniciar() {

        System.out.println(
                "========================================"
        );

        System.out.println(
                "         FIAP BANK ATM - BETA"
        );

        System.out.println(
                "========================================"
        );

        System.out.println(
                "Bem-vindo ao terminal inteligente"
        );

        System.out.println(
                "do FIAP Bank."
        );

        System.out.println();

        System.out.print(
                "Digite seu nome completo: "
        );

        String nome =
                scanner.nextLine();

        Cliente cliente =
                new Cliente(nome);

        System.out.println();

        System.out.println(
                "Olá, "
                        + cliente.getPrimeiroNome()
                        + "!"
        );

        System.out.println(
                "Sua conta digital FIAP Bank"
        );

        System.out.println(
                "está sendo preparada..."
        );

        System.out.println();

        String regex =
                "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";

        String senha;

        while (true) {

            System.out.println(
                    "========================================"
            );

            System.out.println(
                    "      CADASTRO DE SENHA SEGURA"
            );

            System.out.println(
                    "========================================"
            );

            System.out.println(
                    "A senha deve conter:"
            );

            System.out.println(
                    "- Mínimo de 8 caracteres"
            );

            System.out.println(
                    "- Uma letra maiúscula"
            );

            System.out.println(
                    "- Um número"
            );

            System.out.println(
                    "- Um caractere especial"
            );

            System.out.println();

            System.out.print(
                    "Digite sua senha: "
            );

            senha = scanner.nextLine();

            if (senha.matches(regex)) {

                System.out.println();

                System.out.println(
                        "Senha cadastrada com sucesso!"
                );

                break;
            }

            System.out.println();

            System.out.println(
                    "[ERRO] Senha fora do padrão de segurança."
            );

            System.out.println();
        }

        ContaAcesso acesso =
                new ContaAcesso(senha);

        Conta conta =
                ContaFactory
                        .criarContaCorrente(
                                cliente,
                                acesso
                        );

        ContaRepository repository =
                ContaRepository.getInstance();

        repository.salvar(conta);

        Boolean autenticado = false;

        System.out.println();

        System.out.println(
                "========================================"
        );

        System.out.println(
                "         AUTENTICAÇÃO"
        );

        System.out.println(
                "========================================"
        );

        while (acesso.getTentativas() < 3) {

            System.out.print(
                    "Digite sua senha: "
            );

            String senhaDigitada =
                    scanner.nextLine();

            if (acesso.autenticar(
                    senhaDigitada)) {

                autenticado = true;

                System.out.println();

                System.out.println(
                        "Login realizado com sucesso!"
                );

                break;
            }

            System.out.println();

            System.out.println(
                    "[ERRO] Senha incorreta."
            );

            System.out.println(
                    "Tentativas restantes: "
                            + (3 - acesso.getTentativas())
            );

            System.out.println();
        }

        if (!autenticado) {

            System.out.println();

            System.out.println(
                    "========================================"
            );

            System.out.println(
                    "         ACESSO BLOQUEADO"
            );

            System.out.println(
                    "========================================"
            );

            return;
        }

        Integer opcao = 0;

        while (!opcao.equals(5)) {

            System.out.println(
                    "\n========================================"
            );

            System.out.println(
                    "            MENU PRINCIPAL"
            );

            System.out.println(
                    "========================================"
            );

            System.out.println(
                    "[1] Consultar Saldo"
            );

            System.out.println(
                    "[2] Fazer Depósito"
            );

            System.out.println(
                    "[3] Fazer Saque"
            );

            System.out.println(
                    "[4] Histórico de Movimentações"
            );

            System.out.println(
                    "[5] Encerrar Atendimento"
            );

            System.out.println(
                    "========================================"
            );

            System.out.print(
                    "Escolha uma opção: "
            );

            opcao =
                    scanner.nextInt();

            try {

                switch (opcao) {

                    case 1:

                        System.out.println(
                                "\n========================================"
                        );

                        System.out.println(
                                "          CONSULTA DE SALDO"
                        );

                        System.out.println(
                                "========================================"
                        );

                        System.out.println(
                                "Saldo disponível: R$ "
                                        + conta.getSaldo()
                                        .getValor()
                        );

                        System.out.println(
                                "========================================"
                        );

                        break;

                    case 2:

                        System.out.println(
                                "\n========================================"
                        );

                        System.out.println(
                                "             DEPÓSITO"
                        );

                        System.out.println(
                                "========================================"
                        );

                        System.out.print(
                                "Digite o valor do depósito: R$ "
                        );

                        BigDecimal valorDeposito =
                                scanner.nextBigDecimal();

                        conta.depositar(
                                new Dinheiro(
                                        valorDeposito
                                )
                        );

                        System.out.println();

                        System.out.println(
                                "Depósito realizado com sucesso!"
                        );

                        break;

                    case 3:

                        System.out.println(
                                "\n========================================"
                        );

                        System.out.println(
                                "               SAQUE"
                        );

                        System.out.println(
                                "========================================"
                        );

                        System.out.print(
                                "Digite o valor do saque: R$ "
                        );

                        BigDecimal valorSaque =
                                scanner.nextBigDecimal();

                        conta.realizarSaque(
                                new Dinheiro(
                                        valorSaque
                                )
                        );

                        System.out.println();

                        System.out.println(
                                "Saque realizado com sucesso!"
                        );

                        break;

                    case 4:

                        System.out.println(
                                "\n========================================"
                        );

                        System.out.println(
                                "     HISTÓRICO DE MOVIMENTAÇÕES"
                        );

                        System.out.println(
                                "========================================"
                        );

                        DateTimeFormatter formato =
                                DateTimeFormatter.ofPattern(
                                        "dd/MM/yyyy HH:mm:ss"
                                );

                        if (conta.getMovimentacoes()
                                .isEmpty()) {

                            System.out.println();

                            System.out.println(
                                    "Nenhuma movimentação encontrada."
                            );

                        } else {

                            for (Movimentacao movimentacao :
                                    conta.getMovimentacoes()) {

                                System.out.println();

                                System.out.println(
                                        "Data/Hora: "
                                                + movimentacao
                                                .getDataHora()
                                                .format(formato)
                                );

                                System.out.println(
                                        "Tipo: "
                                                + movimentacao
                                                .getTipo()
                                );

                                System.out.println(
                                        "Valor: R$ "
                                                + movimentacao
                                                .getValor()
                                                .getValor()
                                );

                                System.out.println(
                                        "----------------------------------------"
                                );
                            }
                        }

                        break;

                    case 5:

                        System.out.println();

                        System.out.println(
                                "========================================"
                        );

                        System.out.println(
                                " O FIAP Bank agradece sua preferência!"
                        );

                        System.out.println(
                                "========================================"
                        );

                        System.out.println();

                        System.out.println(
                                "Encerrando terminal..."
                        );

                        break;

                    default:

                        System.out.println();

                        System.out.println(
                                "[ERRO] Opção inválida."
                        );
                }

            } catch (Exception e) {

                System.out.println();

                System.out.println(
                        "[ERRO] " + e.getMessage()
                );
            }

            scanner.nextLine();
        }
    }
}