package GuilhermeGomes;

import java.util.Scanner;

public class ggn10 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn10 - 10: Ano bissexto");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um ano: ");
        int ano = sc.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println("O ano � bissexto.");
        } else {
            System.out.println("O ano n�o � bissexto.");
        }

        sc.close();
    }
}

