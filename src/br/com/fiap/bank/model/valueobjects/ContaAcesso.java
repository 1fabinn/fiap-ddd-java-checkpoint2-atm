package br.com.fiapbank.model.valueobjects;

public class ContaAcesso {

    private String senha;
    private Integer tentativas = 0;

    public ContaAcesso(String senha) {
        this.senha = senha;
    }

    public Boolean autenticar(String senhaDigitada) {

        if (senha.equals(senhaDigitada)) {
            return true;
        }

        tentativas++;

        return false;
    }

    public Integer getTentativas() {
        return tentativas;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof ContaAcesso)) {
            return false;
        }

        ContaAcesso outro = (ContaAcesso) obj;

        return senha.equals(outro.senha);
    }
}