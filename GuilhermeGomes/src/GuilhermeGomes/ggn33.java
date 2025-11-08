package GuilhermeGomes;

import java.util.Scanner;

public class ggn33 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn33 - 33. Menu com opção de sair");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            } else if (opcao != 2) {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 2);

        System.out.println("Programa encerrado!");
        sc.close();
    }
}
