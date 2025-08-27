package br.com.voting.vote.models;


import jakarta.persistence.*;

@Entity
@Table(name = "associate")
public class Associate extends BaseEntity {

    @Column(name = "name")
    private String name;

    @Column(name = "cpf")
    private String cpf;

    public Associate() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
