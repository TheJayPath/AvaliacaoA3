package view;

import java.util.Scanner;

public class UsuarioView {
    private Scanner scanner;

    public UsuarioView() {
        this.scanner = new Scanner(System.in);
    }

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    public String selecionarPerfil() {
        System.out.println("Selecione o perfil:");
        System.out.println("1 - Administrador");
        System.out.println("2 - Gerente");
        System.out.println("3 - Colaborador");
        System.out.print("Opção: ");
        String opcao = scanner.nextLine();

        return switch (opcao) {
            case "1" -> "Administrador";
            case "2" -> "Gerente";
            case "3" -> "Colaborador";
            default -> "Colaborador";
        };
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarUsuario(model.Usuario usuario) {
        System.out.println("Usuário cadastrado/atualizado com sucesso:");
        System.out.println(usuario);
    }
}

