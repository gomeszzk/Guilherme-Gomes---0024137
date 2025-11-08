package GuilhermeGomes;

import java.util.Scanner;

public class ggn38 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn38 - 38. Confirmar saída com 's'");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        char resposta;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("Deseja sair? (s/n)");
            resposta = sc.next().toLowerCase().charAt(0);
        } while (resposta != 's');

        System.out.println("Programa encerrado!");
        sc.close();
    }
}
