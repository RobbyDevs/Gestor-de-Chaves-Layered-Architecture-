package com.prophet.gestordechaves.business.model;

public class Laboratorio {
    private int id;
    private String nome;
    private boolean disponivel;

    public Laboratorio(String nome, boolean disponivel) {
        this.nome = nome;
        this.disponivel = disponivel;
    }

    public int getId() {
        return this.id;
    }

    public String getNome() {
        return nome;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    
}
