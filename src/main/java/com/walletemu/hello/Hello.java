package com.walletemu.hello;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "hello")
public class Hello {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    protected Hello() { }

    @Column (name = "nome", nullable = false, length = 50)
    private String nome;
    public Hello(String nome) {
        this.nome = nome;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void alterarNome(String nome) {
        this.nome = nome;
    }


}
