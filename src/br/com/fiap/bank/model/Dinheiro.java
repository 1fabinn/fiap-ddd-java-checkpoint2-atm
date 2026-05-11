package br.com.fiap.bank.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Dinheiro {

    private BigDecimal valor;

    public Dinheiro(BigDecimal valor) {

        if (valor == null) {
            throw new IllegalArgumentException("O valor não pode ser nulo.");
        }

        this.valor = valor;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Dinheiro somar(Dinheiro outroValor) {
        return new Dinheiro(this.valor.add(outroValor.getValor()));
    }

    public Dinheiro subtrair(Dinheiro outroValor) {
        return new Dinheiro(this.valor.subtract(outroValor.getValor()));
    }

    public Boolean maiorOuIgual(Dinheiro outroValor) {
        return this.valor.compareTo(outroValor.getValor()) >= 0;
    }

    public Boolean menorOuIgualZero() {
        return this.valor.compareTo(BigDecimal.ZERO) <= 0;
    }

    @Override
    public String toString() {
        return "R$ " + valor;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Dinheiro dinheiro = (Dinheiro) obj;

        return Objects.equals(valor, dinheiro.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}
