package com.service;

import com.model.Tarefa;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TarefaService {
    static List<Tarefa> lista = new ArrayList();

    public static void adicinarTarefa(Tarefa tarefa) {
        lista.add(tarefa);
        System.out.println("tarefa adicionada com sucesso");
    }

    public static void listarPorPrioridade() {
        lista.sort(Comparator.comparing(Tarefa::getPrioridade));
        lista.stream().forEach(System.out::println);
    }

    public static void removerTarefa(String nome) {

        System.out.println("tarefa removida com sucesso");
    }

    public void atulizarStatus(String nomeTitulo, String n) {
    }


}
