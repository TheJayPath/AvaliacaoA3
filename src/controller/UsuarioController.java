package controller;

import java.util.ArrayList;
import model.Usuario;
import view.UsuarioView;

public class UsuarioController {
    private UsuarioView view;
    private ArrayList<Usuario> usuarios;

    public UsuarioController(UsuarioView view) {
        this.view = view;
        this.usuarios = new ArrayList<>();
    }

    public void cadastrarUsuario() {
        String nome = view.lerTexto("Nome completo: ");
        String cpf = view.lerTexto("CPF: ");
        String email = view.lerTexto("E-mail: ");
        String cargo = view.lerTexto("Cargo no emprego atual: ");
        String login = view.lerTexto("Login: ");
        String senha = view.lerTexto("Senha: ");
        String perfil = view.selecionarPerfil();

        Usuario usuario = new Usuario(nome, cpf, email, cargo, login, senha, perfil);
        usuarios.add(usuario);
        view.mostrarUsuario(usuario);
    }

    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            view.mostrarMensagem("\nNenhum usuário cadastrado.");
            return;
        }
        view.mostrarMensagem("\n📋 Lista de Usuários:");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }

    public Usuario buscarUsuarioPorLogin(String login) {
        for (Usuario u : usuarios) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                return u;
            }
        }
        return null;
    }

    public Usuario buscarUsuarioPorCpf(String cpf) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equalsIgnoreCase(cpf)) {
                return u;
            }
        }
        return null;
    }

    public void atualizarUsuario() {
        String login = view.lerTexto("Digite o login do usuário que deseja atualizar: ");
        Usuario usuario = buscarUsuarioPorLogin(login);

        if (usuario == null) {
            view.mostrarMensagem("Usuário não encontrado.");
            return;
        }

        usuario.setNomeCompleto(view.lerTexto("Novo nome completo: "));
        usuario.setCpf(view.lerTexto("Novo CPF: "));
        usuario.setEmail(view.lerTexto("Novo e-mail: "));
        usuario.setCargo(view.lerTexto("Novo cargo: "));
        usuario.setLogin(view.lerTexto("Novo login: "));
        usuario.setSenha(view.lerTexto("Nova senha: "));
        usuario.setPerfil(view.selecionarPerfil());

        view.mostrarUsuario(usuario);
    }

    public void removerUsuario() {
        String login = view.lerTexto("Digite o login do usuário que deseja remover: ");
        Usuario usuario = buscarUsuarioPorLogin(login);

        if (usuario == null) {
            view.mostrarMensagem("Usuário não encontrado.");
            return;
        }

        usuarios.remove(usuario);
        view.mostrarMensagem("Usuário removido com sucesso!");
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }
}
