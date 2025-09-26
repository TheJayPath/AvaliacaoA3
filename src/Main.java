import view.UsuarioView;
import view.ProjetoView;
import controller.UsuarioController;
import controller.ProjetoController;
import controller.EquipeController;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Criando as Views
        UsuarioView usuarioView = new UsuarioView();
        ProjetoView projetoView = new ProjetoView(scanner);

        // Criando os Controllers
        UsuarioController usuarioController = new UsuarioController(usuarioView);
        ProjetoController projetoController = new ProjetoController(projetoView, usuarioController);
        EquipeController equipeController = new EquipeController(usuarioController, projetoController);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Sistema de Gerenciamento ===");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Listar Usuários");
            System.out.println("3 - Atualizar Usuário");
            System.out.println("4 - Remover Usuário");
            System.out.println("5 - Cadastrar Projeto");
            System.out.println("6 - Listar Projetos");
            System.out.println("7 - Cadastrar Equipe");
            System.out.println("8 - Listar Equipes");
            System.out.println("9 - Remover Equipe");
            System.out.println("10 - Sair");
            System.out.print("Opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1" -> usuarioController.cadastrarUsuario();
                case "2" -> usuarioController.listarUsuarios();
                case "3" -> usuarioController.atualizarUsuario();
                case "4" -> usuarioController.removerUsuario();
                case "5" -> projetoController.cadastrarProjeto();
                case "6" -> projetoController.listarProjetos();
                case "7" -> equipeController.cadastrarEquipe();
                case "8" -> equipeController.listarEquipes();
                case "9" -> equipeController.removerEquipe();
                case "10" -> {
                    System.out.println("Saindo do sistema...");
                    running = false;
                }
                default -> System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}
