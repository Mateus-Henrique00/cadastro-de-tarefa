package Com;

import Com.enums.Processo;
import Com.model.Tarefa;
import Com.service.TarefaService;

import java.sql.SQLData;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op;
        do {
            System.out.println("=========MENU=========");
            System.out.println("1° Cadastrar tarefa");
            System.out.println("2° Listar tarefa ordenada");
            System.out.println("3° Marcar como concluido");
            System.out.println("4° Remover tarefa");
            System.out.println("5° sair");

            System.out.println("digite uma opção");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.println("digite a tarefa");
                    String nomeAtv = sc.nextLine();

                    System.out.println("digite de 1 a 3 prioridade");
                    String prio = sc.nextLine();


                    Tarefa tarefa = new Tarefa(nomeAtv, prio);
                    TarefaService.adicinarTarefa(tarefa);
                    break;

                case 2:
                    System.out.println("digite de 1 a 3 prioridade:");
                    String prio1 = sc.nextLine();
                    TarefaService.ListarPorPrioridade(prio1);
                    break;

                case 3:
                    System.out.println("deseja atualizar qual tarefa: ");
                    String atv = sc.nextLine();

                    System.out.println("situação da tarefa: ");
                    String res = sc.nextLine();
                    TarefaService.atulizarStatus(atv,res);


                    break;

                case 4:
                    System.out.println("digite o titulo da tarefa a ser removido: ");
                    String remove = sc.nextLine();
                    TarefaService.removerTarefa(remove);

            }

        } while (op != 5);
        System.out.println("saindo");
    }
}