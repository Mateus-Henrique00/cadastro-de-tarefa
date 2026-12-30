package com.service;

import com.enums.Status;
import com.model.Tarefa;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TarefaService {
    Tarefa tarefa = new Tarefa();
    static List<Tarefa> lista = new ArrayList();

    public static void adicinarTarefa(Tarefa tarefa) {
        lista.add(tarefa);
        System.out.println("tarefa adicionada com sucesso");
    }

    public static void listarPorPrioridade() {
        lista.sort(Comparator.comparing(Tarefa::getPrioridade));
        lista.stream().forEach(System.out::println);
    }

    public static void removerTarefa(int id) {
        boolean removeu = lista.removeIf(tarefa -> tarefa.getID() == id);
        if(removeu){
            System.out.println("tarefa removida com sucesso");
        }else{
            System.out.println("nenhum tarefa encontrada com ID " + id);
        }
    }

    public static void concluirTarefa(int id) {
        for (Tarefa tarefa : lista) {

            // se o ID desta tarefa for igual ao id recebido:
            if (tarefa.getID() == id) {
                //     mude o status para concluído
                tarefa.setStatusAtv(Status.CONCLUIDO);
                System.out.println("atividade concluida");
                return;
            }
            //     saia do método com return
        }

        System.out.println("nenhum encontrado");
        // se chegou aqui, não encontrou: avise o usuário
    }


}
