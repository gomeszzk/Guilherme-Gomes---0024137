package GuilhermeGomes;

import java.util.Scanner;

public class ggn30 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn30 - 30 Menu até escolher sair.");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Opção 1");
            System.out.println("2 - Opção 2");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu a opção 1!");
                    break;
                case 2:
                    System.out.println("Você escolheu a opção 2!");
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
