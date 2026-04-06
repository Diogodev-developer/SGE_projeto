package ui;

import java.util.Scanner;


public final class Console {

    private static final Scanner scanner = new Scanner(System.in);

    private Console() {}

    public static String lerString(String prompt) {
        String valor;
        do {
            System.out.print(prompt);
            valor = scanner.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("  ⚠  Entrada não pode ser vazia. Tente novamente.");
            }
        } while (valor.isEmpty());
        return valor;
    }

    public static int lerInteiro(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= min && valor <= max) return valor;
                System.out.printf("  ⚠  Valor deve estar entre %d e %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Digite um número inteiro válido.");
            }
        }
    }

    public static double lerDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (valor >= min && valor <= max) return valor;
                System.out.printf("  ⚠  Valor deve estar entre %.1f e %.1f.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Digite um número decimal válido (use vírgula ou ponto).");
            }
        }
    }

    public static String lerCpf(String prompt) {
        String valor;
        do {
            System.out.print(prompt);
            valor = scanner.nextLine().trim();
            if (!valor.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {
                System.out.println("  ⚠  Formato inválido. Use: 000.000.000-00");
                valor = "";
            }
        } while (valor.isEmpty());
        return valor;
    }

    public static String lerCep(String prompt) {
        String valor;
        do {
            System.out.print(prompt);
            valor = scanner.nextLine().trim();
            if (!valor.matches("\\d{5}-\\d{3}")) {
                System.out.println("  ⚠  Formato inválido. Use: 00000-000");
                valor = "";
            }
        } while (valor.isEmpty());
        return valor;
    }

    public static String lerEmail(String prompt) {
        String valor;
        do {
            System.out.print(prompt);
            valor = scanner.nextLine().trim();
            if (!valor.contains("@") || !valor.contains(".")) {
                System.out.println("  ⚠  E-mail inválido.");
                valor = "";
            }
        } while (valor.isEmpty());
        return valor;
    }

    public static void pausar() {
        System.out.print("\n  Pressione ENTER para continuar...");
        scanner.nextLine();
    }

    public static void limparTela() {
        System.out.println("\n".repeat(3));
    }
}
