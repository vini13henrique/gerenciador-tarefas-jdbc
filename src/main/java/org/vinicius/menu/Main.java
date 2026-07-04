package org.vinicius.menu;


import org.vinicius.dao.TarefaDAO;
import org.vinicius.model.Tarefa;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        TarefaDAO tarefaDAO = new TarefaDAO();

        int opcao = 0;


        while (opcao != 6) {

            System.out.println("\n=======Menu do sistema=======");
            System.out.println(" 1 - Cadastrar tarefa");
            System.out.println(" 2 - Listar tarefa");
            System.out.println(" 3 - Buscar apenas uma tarefa");
            System.out.println(" 4 - Atualizar tarefa");
            System.out.println(" 5 - Deletar tarefa");
            System.out.println(" 6 - Sair do sistema");
            System.out.println(" Escolha uma opção ");

            try {
                opcao = teclado.nextInt();
                teclado.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Erro: Informe apenas numeros ");
                teclado.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:

                    System.out.println("Informe o titulo");
                    String titulo = teclado.nextLine();
                    if (titulo.isBlank()) {
                        System.out.println("Titulo não pode esta vázio");
                        break;
                    }

                    System.out.println("Informe a descrição");
                    String descricao = teclado.nextLine();
                    if (descricao.isBlank()) {
                        System.out.println("Informe uma descrição para esta tarefa");
                        break;
                    }

                    Tarefa novaTarefa = new Tarefa(titulo, descricao);
                    tarefaDAO.salvarTarefa(novaTarefa);
                    break;
                case 2:
                    List<Tarefa> tarefas = tarefaDAO.listarTarefa();

                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada");
                    } else {

                        System.out.println("Tarefas cadastradas");
                        for (Tarefa tarefa : tarefas) {
                            System.out.println(tarefa);
                            System.out.println("----------------");
                        }

                    }

                    break;
                case 3:
                    Long idBusca;
                    try {
                        System.out.println("Informe o Id da tarefa");
                        idBusca = teclado.nextLong();
                        teclado.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: Informe apenas numeros ");
                        teclado.nextLine();
                        continue;
                    }

                    Tarefa tarefaEncontrada = tarefaDAO.buscaPorId(idBusca);

                    if (tarefaEncontrada != null) {
                        System.out.println(tarefaEncontrada);
                    } else {
                        System.out.println("Nenhuma tarefa encontrada");
                    }
                    break;
                case 4:
                    long idAtualizar;
                    try {
                        System.out.println("Informe o Id da tarefa");
                        idAtualizar = teclado.nextLong();
                        teclado.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: Informe apenas numeros ");
                        teclado.nextLine();
                        continue;
                    }

                    Tarefa tarefaAtualizar = tarefaDAO.buscaPorId(idAtualizar);

                    if (tarefaAtualizar == null) {
                        System.out.println("Tarefa não encontrada");
                        break;
                    } else {

                        System.out.println("Informe o novo titulo");
                        String novoTitulo = teclado.nextLine();
                        if (novoTitulo.isBlank()) {
                            System.out.println("Titulo não pode estar vázio");
                            break;
                        }

                        System.out.println("Informe a nova descrição");
                        String novaDescricao = teclado.nextLine();
                        if (novaDescricao.isBlank()) {
                            System.out.println("Descrição nao pode estar vázia");
                            break;
                        }

                        System.out.println("Tarefa está concluida ou não ? - (1 para concluido ou 2 para não concluido)");
                        int concluidaOuNao = teclado.nextInt();
                        teclado.nextLine();
                        boolean concluida= false;
                        if (concluidaOuNao == 1) {
                           concluida=true;
                            System.out.println("Tarefa concluida");
                        }else if (concluidaOuNao==2){
                            concluida=false;
                            System.out.println("Tarefa não concluida");
                        }else {
                            System.out.println("Opçao inválida");
                            break;
                        }

                        tarefaAtualizar.setTitulo(novoTitulo);
                        tarefaAtualizar.setDescricao(novaDescricao);
                        tarefaAtualizar.setConcluida(concluida);
                    }

                    tarefaDAO.atualizarTarefa(tarefaAtualizar);
                    break;
                case 5:
                    Long idDeletar;
                    try {
                        System.out.println("Informe o Id da tarefa que deseja deletar?");
                         idDeletar = teclado.nextLong();
                        teclado.nextLine();

                    } catch (InputMismatchException e) {
                        System.out.println("Erro: Informe apenas numeros ");
                        teclado.nextLine();
                        continue;
                    }



                    tarefaDAO.deletarTarefaPorId(idDeletar);


                    break;
                case 6:
                    System.out.println("Sistema finalizando");
                    break;
                default:
                    System.out.println("Opção inválida");
            }

        }


        teclado.close();
    }
}