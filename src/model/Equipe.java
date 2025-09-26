package model;

import java.util.ArrayList;

public class Equipe {
    private String nome;
    private String descricao;
    private ArrayList<Usuario> membros;
    private ArrayList<Projeto> projetos;

    public Equipe(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.membros = new ArrayList<>();
        this.projetos = new ArrayList<>();
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public ArrayList<Usuario> getMembros() { return membros; }
    public ArrayList<Projeto> getProjetos() { return projetos; }

    // Métodos para manipular membros
    public void adicionarMembro(Usuario usuario) {
        if (!membros.contains(usuario)) {
            membros.add(usuario);
        }
    }

    public void removerMembro(Usuario usuario) {
        membros.remove(usuario);
    }

    // Métodos para manipular projetos
    public void adicionarProjeto(Projeto projeto) {
        if (!projetos.contains(projeto)) {
            projetos.add(projeto);
        }
    }

    public void removerProjeto(Projeto projeto) {
        projetos.remove(projeto);
    }

    @Override
    public String toString() {
        StringBuilder membrosStr = new StringBuilder();
        for (Usuario u : membros) {
            membrosStr.append(u.getNomeCompleto()).append(", ");
        }
        String membrosFormat = membrosStr.length() > 0 ? membrosStr.substring(0, membrosStr.length() - 2) : "Nenhum";

        StringBuilder projetosStr = new StringBuilder();
        for (Projeto p : projetos) {
            projetosStr.append(p.getDescricao()).append(", ");
        }
        String projetosFormat = projetosStr.length() > 0 ? projetosStr.substring(0, projetosStr.length() - 2) : "Nenhum";

        return "Equipe: " + nome +
               "\nDescrição: " + descricao +
               "\nMembros: " + membrosFormat +
               "\nProjetos: " + projetosFormat;
    }
}
