package br.com.fiapbank.model.entidades;

import br.com.fiapbank.model.enumeracoes.TipoMovimentacao;
import br.com.fiapbank.model.valueobjects.Dinheiro;

import java.time.LocalDateTime;

public class Movimentacao {

    private LocalDateTime dataHora;
    private TipoMovimentacao tipo;
    private Dinheiro valor;

    public Movimentacao(
            TipoMovimentacao tipo,
            Dinheiro valor
    ) {

        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public Dinheiro getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Movimentacao)) {
            return false;
        }

        Movimentacao outra =
                (Movimentacao) obj;

        return tipo.equals(outra.tipo);
    }
}