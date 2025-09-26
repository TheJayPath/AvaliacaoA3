package controller;

import java.util.ArrayList;
import java.util.Scanner;
import model.Equipe;
import model.Projeto;
import model.Usuario;

public class EquipeController {
    private UsuarioController usuarioController;
    private ProjetoController projetoController;
    private ArrayList<Equipe> equipes;
    private Scanner scanner;

    public EquipeController(UsuarioController usuarioController, ProjetoController projetoController) {
        this.usuarioController = usuarioController;
        this.projetoController = projetoController;
        this.equipes = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void cadastrarEquipe() {
        System.out.print("Nome da equipe: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição da equipe: ");
        String descricao = scanner.nextLine();

        Equipe equipe = new Equipe(nome, descricao);

        // Adicionar membros
        while (true) {
            System.out.print("Digite o CPF do membro a adicionar (ou 'sair' para terminar): ");
            String cpf = scanner.nextLine();
            if (cpf.equalsIgnoreCase("sair")) break;

            Usuario usuario = usuarioController.buscarUsuarioPorCpf(cpf);
            if (usuario == null) {
                System.out.println("Usuário não encontrado.");
                continue;
            }

            equipe.adicionarMembro(usuario);
            System.out.println("Membro adicionado: " + usuario.getNomeCompleto());
        }

        // Adicionar projetos
        while (true) {
            System.out.print("Digite a descrição do projeto a vincular (ou 'sair' para terminar): ");
            String descProj = scanner.nextLine();
            if (descProj.equalsIgnoreCase("sair")) break;

            Projeto projeto = projetoController.buscarProjetoPorDescricao(descProj);
            if (projeto == null) {
                System.out.println("Projeto não encontrado.");
                continue;
            }

            equipe.adicionarProjeto(projeto);
            System.out.println("Projeto vinculado: " + projeto.getDescricao());
        }

        equipes.add(equipe);
        System.out.println("Equipe cadastrada com sucesso!");
    }

    public void listarEquipes() {
        if (equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
            return;
        }
        System.out.println("\n📋 Lista de Equipes:");
        for (Equipe e : equipes) {
            System.out.println(e);
            System.out.println("----------------------");
        }
    }

    public void removerEquipe() {
        System.out.print("Digite o nome da equipe a remover: ");
        String nome = scanner.nextLine();
        Equipe equipe = null;
        for (Equipe e : equipes) {
            if (e.getNome().equalsIgnoreCase(nome)) {
                equipe = e;
                break;
            }
        }

        if (equipe == null) {
            System.out.println("Equipe não encontrada.");
            return;
        }

        equipes.remove(equipe);
        System.out.println("Equipe removida com sucesso!");
    }

    public ArrayList<Equipe> getEquipes() {
        return equipes;
    }
}
