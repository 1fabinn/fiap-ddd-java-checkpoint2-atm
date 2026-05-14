package br.com.fiapbank.model.valueobjects;

import java.math.BigDecimal;

public class Dinheiro {

    private BigDecimal valor;

    public Dinheiro(BigDecimal valor) {
        this.valor = valor;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Dinheiro somar(Dinheiro outro) {

        return new Dinheiro(
                valor.add(outro.getValor())
        );
    }

    public Dinheiro subtrair(Dinheiro outro) {

        return new Dinheiro(
                valor.subtract(outro.getValor())
        );
    }

    public Boolean maiorOuIgual(Dinheiro outro) {

        return valor.compareTo(
                outro.getValor()
        ) >= 0;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Dinheiro)) {
            return false;
        }

        Dinheiro outro = (Dinheiro) obj;

        return valor.equals(
                outro.getValor()
        );
    }
}