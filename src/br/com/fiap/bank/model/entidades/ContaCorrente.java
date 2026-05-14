package br.com.fiapbank.model.entidades;

import br.com.fiapbank.model.enumeracoes.TipoMovimentacao;
import br.com.fiapbank.model.valueobjects.ContaAcesso;
import br.com.fiapbank.model.valueobjects.Dinheiro;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {

    private final BigDecimal TAXA =
            new BigDecimal("5.00");

    public ContaCorrente(
            Cliente cliente,
            ContaAcesso contaAcesso
    ) {

        super(cliente, contaAcesso);
    }

    @Override
    protected void aplicarRegraDeTaxa() {

        Dinheiro taxa =
                new Dinheiro(TAXA);

        saldo = saldo.subtrair(taxa);

        movimentacoes.add(
                new Movimentacao(
                        TipoMovimentacao.TAXA,
                        taxa
                )
        );
    }

    @Override
    protected BigDecimal obterTaxaSaque() {

        return TAXA;
    }
}