package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import model.Projeto;
import model.Usuario;
import view.ProjetoView;

public class ProjetoController {
    private ProjetoView view;
    private UsuarioController usuarioController;
    private ArrayList<Projeto> projetos;

    public ProjetoController(ProjetoView view, UsuarioController usuarioController) {
        this.view = view;
        this.usuarioController = usuarioController;
        this.projetos = new ArrayList<>();
    }

    public void cadastrarProjeto() {
        String descricao = view.lerDescricao();
        LocalDate dataInicio = view.lerData("Data de início (dd/MM/yyyy): ");
        LocalDate dataPrevista = view.lerData("Data prevista para entrega (dd/MM/yyyy): ");
        String status = view.lerStatus();

        String cpfGerente = view.lerCpfGerente();
        Usuario gerente = usuarioController.buscarUsuarioPorCpf(cpfGerente);
        if (gerente == null) {
            System.out.println("Gerente não encontrado. Cadastro do projeto cancelado.");
            return;
        }

        Projeto projeto = new Projeto(descricao, dataInicio, dataPrevista, status, gerente);
        projetos.add(projeto);
        System.out.println("Projeto cadastrado com sucesso!");
    }

    public void listarProjetos() {
        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.");
            return;
        }
        System.out.println("\n📋 Lista de Projetos:");
        for (Projeto p : projetos) {
            System.out.println(p);
            System.out.println("----------------------");
        }
    }

    public Projeto buscarProjetoPorDescricao(String descricao) {
        for (Projeto p : projetos) {
            if (p.getDescricao().equalsIgnoreCase(descricao)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Projeto> getProjetos() {
        return projetos;
    }
}
