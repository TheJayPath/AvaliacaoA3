package view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ProjetoView {
    private Scanner scanner;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ProjetoView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String lerDescricao() {
        System.out.print("Descrição do projeto: ");
        return scanner.nextLine();
    }

    public LocalDate lerData(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                return LocalDate.parse(entrada, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use dd/MM/yyyy.");
            }
        }
    }

    public String lerStatus() {
        System.out.println("Selecione o status do projeto:");
        System.out.println("1 - Planejado");
        System.out.println("2 - Em andamento");
        System.out.println("3 - Concluído");
        System.out.println("4 - Cancelado");
        System.out.print("Opção: ");
        String opcao = scanner.nextLine();
        return switch (opcao) {
            case "1" -> "Planejado";
            case "2" -> "Em andamento";
            case "3" -> "Concluído";
            case "4" -> "Cancelado";
            default -> "Planejado";
        };
    }

    public String lerCpfGerente() {
        System.out.print("CPF do gerente responsável: ");
        return scanner.nextLine();
    }
}
