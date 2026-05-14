package br.com.fiapbank.model.entidades;

import java.time.LocalDate;
import java.util.UUID;

public abstract class BaseEntity {

    private UUID id;
    private LocalDate dataCriacao;

    public BaseEntity() {

        this.id = UUID.randomUUID();
        this.dataCriacao = LocalDate.now();
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }
}
