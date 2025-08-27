package br.edu.fatecpg.sistema.view;
import br.edu.fatecpg.sistema.model.Banco;
import br.edu.fatecpg.sistema.controller.TarefaController;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TarefaController tc = new TarefaController();
        int opcao;

        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("------ Menu ------");
            System.out.println("1 - Criar Tarefa");
            System.out.println("2 - Editar Tarefa");
            System.out.println("3 - Excluir Tarefa");
            System.out.println("4 - Marcar Tarefa como concluida");
            System.out.println("5 - Mostrar tarefas");
            System.out.println("------------------");
            System.out.println("Escolha uma opção ou digite 0 para sair");
            opcao = sc.nextInt();
            switch (opcao){
                case 1:
                    System.out.println("- CADASTRO DE TAREFAS -");
                    System.out.println("Digite o id da tarefa: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Digite o nome da tarefa: ");
                    String nomeI = sc.nextLine();
                    System.out.println("Digite a categoria da tarefa: ");
                    String categoriaI = sc.nextLine().trim().toLowerCase();
                    String msgI = tc.inserirTarefa(id,false,nomeI,categoriaI);
                    System.out.println(msgI);
                    break;
                case 2:
                    System.out.println("- EDITAR TAREFA -");
                    System.out.println("Digite o id da tarefa que voce deseja editar: ");
                    int idE = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Digite o novo nome da tarefa: ");
                    String nomeE = sc.nextLine();
                    System.out.println("Digite a nova categoria da tarefa: ");
                    String categoriaE = sc.nextLine().trim().toLowerCase();
                    String msgE = tc.editarTarefa(idE,false,nomeE,categoriaE);
                    System.out.println(msgE);
                    break;
                case 3:
                    System.out.println("- EXCLUIR TAREFA -");
                    System.out.println("Digite o id da tarefa que voce deseja excluir: ");
                    int idD = sc.nextInt();
                    sc.nextLine();
                    String msgD = tc.deletarTarefas(idD);
                    System.out.println(msgD);
                    break;
                case 4:
                    System.out.println("- MARCAR TAREFA COMO CONCLUIDA -");
                    System.out.println("Digite o id da tarefa que voce deseja marcar como concluida: ");
                    int idC = sc.nextInt();
                    sc.nextLine();
                    String msgC = tc.atualizarStatus(idC);
                    System.out.println(msgC);
                    break;
                case 5:
                    int filtro;
                    do {
                        System.out.println("- MOSTRAR TAREFAS -");
                        System.out.println("1 - Mostrar todas as tarefas");
                        System.out.println("2 - Filtrar por categoria");
                        System.out.println("3 - Filtrar por status");
                        System.out.println("Escolha um opção ou aperte 0 para sair");
                        filtro = sc.nextInt();
                        sc.nextLine();
                        switch (filtro){
                            case 1:
                                String msgM = tc.mostrarTarefas();
                                System.out.println(msgM);
                                break;
                            case 2:
                                System.out.println("Qual categoria você deseja filtrar? ");
                                String cg = sc.nextLine().trim().toLowerCase();
                                String msgCG = tc.ListarCategorias(cg);
                                System.out.println(msgCG);
                                break;
                            case 3:
                                System.out.println("concluida ou pendente?");
                                String resp = sc.nextLine().trim().toLowerCase();
                                boolean status;
                                if(resp.equalsIgnoreCase("concluida")){
                                    status = true;
                                    String msgCO = tc.ListarStatus(status);
                                    System.out.println(msgCO);
                                } else if (resp.equalsIgnoreCase("pendente")) {
                                    status = false;
                                    String msgPE = tc.ListarStatus(status);
                                    System.out.println(msgPE);
                                }
                                else {
                                    System.out.println("opção invalida");
                                }
                                break;
                            case 0:
                                System.out.printf("Voltando para o menu inicial... \n");
                                break;
                            default:
                                System.out.printf("Erro, digite uma opção valida");
                        }
                    }while (filtro != 0);

                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida, tente novamente");

            }
        } while (opcao != 0);
        sc.close();


    }
}
