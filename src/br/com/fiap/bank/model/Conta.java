package br.com.fiap.bank.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta extends BaseEntity {

    private Cliente cliente;
    private ContaAcesso contaAcesso;
    private Dinheiro saldo;
    private List<Movimentacao> historico;

    public Conta(
            Cliente cliente,
            ContaAcesso contaAcesso
    ) {

        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = new Dinheiro(BigDecimal.ZERO);
        this.historico = new ArrayList<>();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public List<Movimentacao> getHistorico() {
        return historico;
    }

    public Boolean autenticar(String senha) {
        return contaAcesso.autenticar(senha);
    }

    public void depositar(Dinheiro valor) {

        validarValor(valor);

        saldo = saldo.somar(valor);

        registrarMovimentacao(
                TipoMovimentacao.DEPOSITO,
                valor
        );
    }

    public void realizarSaque(Dinheiro valor) {

        validarValor(valor);

        if (!saldo.maiorOuIgual(valor)) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }

        saldo = saldo.subtrair(valor);

        registrarMovimentacao(
                TipoMovimentacao.SAQUE,
                valor
        );

        aplicarRegraDeTaxa();
    }

    protected abstract void aplicarRegraDeTaxa();

    protected void descontarTaxa(Dinheiro taxa) {

        saldo = saldo.subtrair(taxa);

        registrarMovimentacao(
                TipoMovimentacao.TAXA,
                taxa
        );
    }

    protected void registrarRendimento(Dinheiro rendimento) {

        saldo = saldo.somar(rendimento);

        registrarMovimentacao(
                TipoMovimentacao.RENDIMENTO,
                rendimento
        );
    }

    private void validarValor(Dinheiro valor) {

        if (valor == null || valor.menorOuIgualZero()) {
            throw new IllegalArgumentException("Valor inválido.");
        }
    }

    protected void registrarMovimentacao(
            TipoMovimentacao tipo,
            Dinheiro valor
    ) {

        historico.add(
                new Movimentacao(tipo, valor)
        );
    }
}
