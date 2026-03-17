import java.util.Scanner;

/**
 * Projeto didático para demonstrar:
 * - Entrada, processamento e saída
 * - Estruturas de decisão
 * - Estruturas de repetição
 */
public class EstruturasBasicas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        // DO-WHILE: executa pelo menos uma vez
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Estrutura de decisão (if/else)");
            System.out.println("2 - Estrutura de decisão (switch)");
            System.out.println("3 - Estrutura de repetição (for)");
            System.out.println("4 - Estrutura de repetição (while)");
            System.out.println("5 - Estrutura de repetição (do-while)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            // SWITCH: estrutura de decisão
            switch (opcao) {
                case 1:
                    exemploIfElse(scanner);
                    break;
                case 2:
                    exemploSwitch(scanner);
                    break;
                case 3:
                    exemploFor();
                    break;
                case 4:
                    exemploWhile(scanner);
                    break;
                case 5:
                    exemploDoWhile(scanner);
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    /**
     * Exemplo de IF/ELSE
     */
    public static void exemploIfElse(Scanner scanner) {
        System.out.print("\nDigite sua idade: ");
        int idade = scanner.nextInt();

        // PROCESSAMENTO + DECISÃO
        if (idade < 18) {
            System.out.println("Você é menor de idade.");
        } else if (idade >= 18 && idade < 60) {
            System.out.println("Você é adulto.");
        } else {
            System.out.println("Você é idoso.");
        }
    }

    /**
     * Exemplo de SWITCH
     */
    public static void exemploSwitch(Scanner scanner) {
        System.out.print("\nDigite um número de 1 a 7: ");
        int dia = scanner.nextInt();

        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                System.out.println("Número inválido!");
        }
    }

    /**
     * Exemplo de FOR
     */
    public static void exemploFor() {
        System.out.println("\nContagem de 1 até 10 usando FOR:");

        // FOR: ideal quando sabemos quantas repetições
        for (int i = 1; i <= 10; i++) {
            System.out.println("Número: " + i);
        }
    }

    /**
     * Exemplo de WHILE
     */
    public static void exemploWhile(Scanner scanner) {
        int numero = 0;

        System.out.println("\nDigite números (0 para parar):");

        // WHILE: repete enquanto a condição for verdadeira
        while (numero != 0) {
            numero = scanner.nextInt();
            System.out.println("Você digitou: " + numero);
        }

        System.out.println("Loop encerrado.");
    }

    /**
     * Exemplo de DO-WHILE
     */
    public static void exemploDoWhile(Scanner scanner) {
        int senha;

        // DO-WHILE: executa ao menos uma vez
        do {
            System.out.print("\nDigite a senha (1234): ");
            senha = scanner.nextInt();

            if (senha != 1234) {
                System.out.println("Senha incorreta!");
            }

        } while (senha != 1234);

        System.out.println("Acesso liberado!");
    }
}
