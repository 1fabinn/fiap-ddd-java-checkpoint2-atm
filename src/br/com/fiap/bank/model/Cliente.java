package br.com.fiap.bank.model;

import java.util.Objects;

public class Cliente extends BaseEntity {

    private String nomeCompleto;

    public Cliente(String nomeCompleto) {

        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }

        this.nomeCompleto = nomeCompleto;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    @Override
    public boolean equals(Object obj) {

        if (!super.equals(obj)) {
            return false;
        }

        Cliente cliente = (Cliente) obj;

        return Objects.equals(nomeCompleto, cliente.nomeCompleto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nomeCompleto);
    }
}
