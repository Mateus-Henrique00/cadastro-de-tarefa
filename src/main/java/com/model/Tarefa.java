package com.model;

import com.enums.Status;

public class Tarefa {
    private static int contador = 1;
    private  int ID;
    private String titulo;
    private int prioridade;
    private Status statusAtv;

    public Tarefa() {
    }

    public Tarefa(String titulo, int prioridade) {
        this.titulo = titulo;
        this.prioridade = prioridade;
        this.ID = contador ++;
        this.statusAtv = Status.EM_ANDAMENTO;
    }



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

    public Status getStatusAtv(Status processo) {
        return statusAtv;
    }

    public void setStatusAtv(Status statusAtv) {
        this.statusAtv = statusAtv;
    }

    public int getID() {
        return ID;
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
