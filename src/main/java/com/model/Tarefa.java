package com.model;

import com.enums.Processo;

public class Tarefa {
    private static int contador = 1;
    private  int ID;
    private String titulo;
    private int prioridade;
    private Processo statusAtv;

    public Tarefa() {
    }

    public Tarefa(String titulo, int prioridade) {
        this.titulo = titulo;
        this.prioridade = prioridade;
        this.ID = contador ++;


    }
    ;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }

    public Processo getStatusAtv(Processo processo) {
        return statusAtv;
    }

    public void setStatusAtv(Processo statusAtv) {
        this.statusAtv = statusAtv;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "id=" + ID +
                ", titulo='" + titulo + '\'' +
                ", prioridade='" + prioridade + '\'' +
                ", statusAtv=" + statusAtv +
                '}';
    }
}
