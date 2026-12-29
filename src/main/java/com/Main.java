package com;
import com.model.Tarefa;
import com.service.TarefaService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String op;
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
                    int prio = 0;
                    try {
                        String p = sc.nextLine();
                        prio = Integer.parseInt(p);
                    } catch (NumberFormatException e) {
                        System.out.println("letras ou numeros invalidos");
                        break;
                    }


                    Tarefa tarefa = new Tarefa(nomeAtv, prio);
                    TarefaService.adicinarTarefa(tarefa);
                    break;

                case 2:

                    break;

                case 3:


                    break;

                case 4:
                    System.out.println("digite o titulo da tarefa a ser removido: ");
                    String remove = sc.nextLine();
                    TarefaService.removerTarefa(remove);

            }

        } while (opcao != 5);
        System.out.println("saindo");
    }
}