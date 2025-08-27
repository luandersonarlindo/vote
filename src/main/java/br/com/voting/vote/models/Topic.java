package br.com.voting.vote.models;

import jakarta.persistence.*;

@Entity
@Table(name = "topic")
public class Topic extends BaseEntity {

    @Column(name = "name")
    private String name;

    public Topic(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
