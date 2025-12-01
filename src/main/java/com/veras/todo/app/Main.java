package com.veras.todo.app;

import com.veras.todo.model.Tarefa;
import com.veras.todo.service.TarefaService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TarefaService service = new TarefaService();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n=== GERENCIADOR DE TAREFAS (VERAS TODO) ===");
            System.out.println("1. Cadastrar Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Atualizar Tarefa");
            System.out.println("4. Excluir Tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = 0;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Descrição: ");
                    String desc = scanner.nextLine();
                    System.out.print("Data de Conclusão (dd/MM/yyyy): ");
                    LocalDate data = LocalDate.parse(scanner.nextLine(), formatter);

                    service.cadastrarTarefa(titulo, desc, data);
                    System.out.println("✅ Tarefa cadastrada com sucesso!");
                    break;

                case 2:
                    System.out.println("\n--- Lista de Tarefas ---");
                    for (Tarefa t : service.listarTarefas()) {
                        System.out.println(t);
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID da tarefa para atualizar: ");
                    int idAt = Integer.parseInt(scanner.nextLine());
                    System.out.print("Novo Título: ");
                    String novoTitulo = scanner.nextLine();
                    System.out.print("Nova Descrição: ");
                    String novaDesc = scanner.nextLine();
                    System.out.print("Nova Data (dd/MM/yyyy): ");
                    LocalDate novaData = LocalDate.parse(scanner.nextLine(), formatter);

                    if (service.atualizarTarefa(idAt, novoTitulo, novaDesc, novaData)) {
                        System.out.println("✅ Tarefa atualizada!");
                    } else {
                        System.out.println("❌ Tarefa não encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID da tarefa para excluir: ");
                    int idDel = Integer.parseInt(scanner.nextLine());
                    if (service.excluirTarefa(idDel)) {
                        System.out.println("✅ Tarefa removida!");
                    } else {
                        System.out.println("❌ Tarefa não encontrada.");
                    }
                    break;

                case 5:
                    System.out.println("Saindo... Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }
}