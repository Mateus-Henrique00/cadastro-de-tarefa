package com;

import com.enums.Status;
import com.model.Tarefa;
import com.service.TarefaService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String op;
        int prio;
        int opcao = 0;
        do {

            System.out.println("=========MENU=========");
            System.out.println("1° Cadastrar tarefa");
            System.out.println("2° Listar tarefa ordenada");
            System.out.println("3° Marcar como concluido");
            System.out.println("4° Remover tarefa");
            System.out.println("5° sair");

            System.out.println("digite uma opção");
            try {
                op = sc.nextLine();
                opcao = Integer.parseInt(op);

            } catch (NumberFormatException e) {
                opcao = 0;
                System.out.println("letras ou numeros invalidos");
            }

            switch (opcao) {
                case 1:
                    System.out.println("digite a tarefa");
                    String nomeAtv = sc.nextLine();

                    System.out.println("digite de 1 a 3 prioridade");
                    try {
                        String p = sc.nextLine();
                        prio = Integer.parseInt(p);

                    } catch (NumberFormatException e) {
                        System.out.println("letras ou numeros invalidos");
                        break;
                    }
                    if (prio == 1 || prio == 2 || prio == 3) {

                        Tarefa tarefa = new Tarefa(nomeAtv, prio);
                        TarefaService.adicinarTarefa(tarefa);
                        break;
                    } else {
                        System.out.println("Você digitou algum numero que não corresponde a 1,2,3");
                        break;
                    }
                case 2:
                    TarefaService.listarPorPrioridade();
                    break;

                case 3:
                    System.out.println("digite o id da tarefa a ser concluido");
                    int i = 0;
                    try {
                        String re = sc.nextLine();
                        i = Integer.parseInt(re);
                    } catch (NumberFormatException e) {
                        System.out.println("letra ou numero digitado não corresponde ao id");
                        break;
                    }
                    TarefaService.concluirTarefa(i);

                    break;

                case 4:
                    System.out.println("digite o ID da tarefa a ser removido: ");
                    int remo = 0;
                    try {
                        String remove = sc.nextLine();
                        remo = Integer.parseInt(remove);
                    } catch (NumberFormatException e) {
                        System.out.println("letra ou numero digitado não corresponde ao id");
                        break;
                    }
                    TarefaService.removerTarefa(remo);
                    break;


                case 5:
                    System.out.println("saindo");
                    break;

                default:
                    System.out.println("Opção invalida");
                    break;

            }

        } while (opcao != 5);

    }
}