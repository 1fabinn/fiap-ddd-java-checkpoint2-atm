package br.com.fiapbank.model.entidades;

public class Cliente extends BaseEntity {

    private String nomeCompleto;

    public Cliente(String nomeCompleto) {

        if (nomeCompleto == null ||
                nomeCompleto.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nome inválido"
            );
        }

        this.nomeCompleto =
                nomeCompleto.trim();
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getPrimeiroNome() {

        return nomeCompleto.split(" ")[0];
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Cliente)) {
            return false;
        }

        Cliente outro = (Cliente) obj;

        return nomeCompleto.equals(
                outro.getNomeCompleto()
        );
    }
}
