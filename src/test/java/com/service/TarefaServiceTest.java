package com.service;

import com.enums.Status;
import com.model.Tarefa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TarefaServiceTest {

    @BeforeEach
    void limpar() {
        TarefaService.lista.clear();
    }

    @Test
    void adicinarTarefa() {
        Tarefa tarefa = new Tarefa("Correr",1);
        TarefaService.adicinarTarefa(tarefa);
        assertEquals(1,TarefaService.lista.size());
    }

    @Test
    void listarPorPrioridade() {
    }

    @Test
    void removerTarefa() {
        Tarefa tarefa = new Tarefa("Correr",1);
        TarefaService.adicinarTarefa(tarefa);
        TarefaService.removerTarefa(tarefa.getID());
        assertEquals(0,TarefaService.lista.size());
    }

    @Test
    void removerIdInexistente() {
        Tarefa tarefa = new Tarefa("Correr",1);
        TarefaService.adicinarTarefa(tarefa);
        TarefaService.removerTarefa(-1);
        assertEquals(1,TarefaService.lista.size());
    }

    @Test
    void concluirTarefa() {
        Tarefa tarefa = new Tarefa("Correr",1);
        TarefaService.adicinarTarefa(tarefa);
        TarefaService.concluirTarefa(tarefa.getID());
        assertEquals(Status.CONCLUIDO,tarefa.getStatusAtv());

    }
}