package com.service;

import com.model.Tarefa;

import java.util.ArrayList;
import java.util.List;

public class TarefaService {
    static List<Tarefa> lista = new ArrayList();

    public static void adicinarTarefa(Tarefa tarefa) {
        lista.add(tarefa);
        System.out.println("tarefa adicionada com sucesso");
    }

    public static void listarPorPrioridade(String n) {
        //List<Tarefa> u = lista.stream().filter(T -> T.getPrioridade()).toList();
        //System.out.println(u);
    }

    public static void removerTarefa(String nome) {

        System.out.println("tarefa removida com sucesso");
    }

    public void atulizarStatus(String nomeTitulo, String n) {
    }


}
