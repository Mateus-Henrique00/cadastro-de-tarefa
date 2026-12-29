package Com.model;

import Com.enums.Processo;

public class Tarefa {
    private  int ID;
    private String titulo;
    private String prioridade;
    private Processo statusAtv = null;

    public Tarefa() {
    }

    public Tarefa( String titulo, String prioridade) {
        this.ID = ID;
        this.titulo = titulo;
        this.prioridade = prioridade;
    }

    public Tarefa(String titulo, String prioridade, Processo statusAtv) {
        this.titulo = titulo;
        this.prioridade = prioridade;
        this.statusAtv = statusAtv;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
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
