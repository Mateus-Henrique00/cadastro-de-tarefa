package Com.service;

import Com.enums.Processo;
import Com.model.Tarefa;

import java.util.ArrayList;
import java.util.List;

public class TarefaService {
    static List<Tarefa> lista = new ArrayList();

    public static void adicinarTarefa(Tarefa tarefa) {
        lista.add(tarefa);
        System.out.println("tarefa adicionada com sucesso");
    }

    public static void ListarPorPrioridade(String n) {
        List<Tarefa> u = lista.stream().filter(T -> T.getPrioridade().equals(n)).toList();
        System.out.println(u);
    }

    public static void removerTarefa(String nome) {
        lista.removeIf(tarefa -> tarefa.getTitulo().equals(nome));
        System.out.println("tarefa removida com sucesso");
    }

    public static void atulizarStatus(String nomeTitulo, String n) {
        ;
    }


}
