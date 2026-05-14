package br.com.fiapbank.model.entidades;

import br.com.fiapbank.model.enumeracoes.TipoMovimentacao;
import br.com.fiapbank.model.valueobjects.ContaAcesso;
import br.com.fiapbank.model.valueobjects.Dinheiro;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta extends BaseEntity {

    protected Cliente cliente;
    protected ContaAcesso contaAcesso;
    protected Dinheiro saldo;

    protected List<Movimentacao> movimentacoes =
            new ArrayList<>();

    public Conta(
            Cliente cliente,
            ContaAcesso contaAcesso
    ) {

        this.cliente = cliente;
        this.contaAcesso = contaAcesso;

        this.saldo =
                new Dinheiro(BigDecimal.ZERO);
    }

    public void depositar(Dinheiro valor) {

        if (valor.getValor()
                .compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Valor inválido"
            );
        }

        saldo = saldo.somar(valor);

        movimentacoes.add(
                new Movimentacao(
                        TipoMovimentacao.DEPOSITO,
                        valor
                )
        );
    }

    public void realizarSaque(Dinheiro valor) {

        if (valor.getValor()
                .compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Valor inválido"
            );
        }

        BigDecimal valorTotal =
                valor.getValor().add(
                        obterTaxaSaque()
                );

        if (saldo.getValor()
                .compareTo(valorTotal) < 0) {

            throw new IllegalArgumentException(
                    "Saldo insuficiente"
            );
        }

        saldo = saldo.subtrair(valor);

        movimentacoes.add(
                new Movimentacao(
                        TipoMovimentacao.SAQUE,
                        valor
                )
        );

        aplicarRegraDeTaxa();
    }

    protected abstract void aplicarRegraDeTaxa();

    protected abstract BigDecimal obterTaxaSaque();

    public Dinheiro getSaldo() {
        return saldo;
    }

    public List<Movimentacao> getMovimentacoes() {
        return movimentacoes;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }
}
