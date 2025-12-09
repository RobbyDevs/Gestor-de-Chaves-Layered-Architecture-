package com.prophet.gestordechaves.business.model;

import java.time.LocalDateTime;

public class Registro {
    private int id;
    private Usuario solicitante;
    private Laboratorio laboratorio;
    private LocalDateTime horaSolicitacao;
    private Usuario devolvedor;
    private LocalDateTime horaDevolucao;

    public Registro(Usuario solicitante, Laboratorio laboratorio, LocalDateTime horaSolicitacao) {
        this.solicitante = solicitante;
        this.laboratorio = laboratorio;
        this.horaSolicitacao = horaSolicitacao;
    }

    public void registrarDevolucao(Usuario devolvedor, LocalDateTime horaDevolucao) {
        this.devolvedor = devolvedor;
        this.horaDevolucao = horaDevolucao;
    }

    public int getId() {
        return id;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public Laboratorio getLaboratorio() {
        return laboratorio;
    }

    public LocalDateTime getHoraSolicitacao() {
        return horaSolicitacao;
    }

    public Usuario getDevolvedor() {
        return devolvedor;
    }

    public LocalDateTime getHoraDevolucao() {
        return horaDevolucao;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }

    public void setHoraSolicitacao(LocalDateTime horaSolicitacao) {
        this.horaSolicitacao = horaSolicitacao;
    }

    public void setDevolvedor(Usuario devolvedor) {
        this.devolvedor = devolvedor;
    }

    public void setHoraDevolucao(LocalDateTime horaDevolucao) {
        this.horaDevolucao = horaDevolucao;
    }

    
}
