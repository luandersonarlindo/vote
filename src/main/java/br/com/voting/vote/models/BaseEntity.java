package br.com.voting.vote.models;

import jakarta.persistence.*;

/**
 * Classe base para todas as entidades do sistema que possuem um ID.
 */
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
