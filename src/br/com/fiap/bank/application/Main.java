package br.com.fiapbank.application;

import br.com.fiapbank.presentation.TerminalBancarioController;

public class Main {

    public static void main(String[] args) {

        TerminalBancarioController controller =
                new TerminalBancarioController();

        controller.iniciar();
    }
}