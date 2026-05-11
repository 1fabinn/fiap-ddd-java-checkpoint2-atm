package br.com.fiap.bank.model;

import java.util.Objects;

public class ContaAcesso {

    private String senha;

    public ContaAcesso(String senha) {

        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha inválida.");
        }

        this.senha = senha;
    }

    public Boolean autenticar(String senha) {
        return this.senha.equals(senha);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        ContaAcesso that = (ContaAcesso) obj;

        return Objects.equals(senha, that.senha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(senha);
    }
}
