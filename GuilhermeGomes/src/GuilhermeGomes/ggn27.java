package GuilhermeGomes;

import java.util.Scanner;

public class ggn27 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn27 - 27 Quantidade de números ímpares digitados.");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int contador = 0, i = 1;

        while (i <= 10) {
            System.out.print("Digite o número " + i + ": ");
            int num = sc.nextInt();

            if (num % 2 != 0) {
                contador++;
            }

            i++;
        }

        System.out.println("Quantidade de números ímpares digitados: " + contador);
        sc.close();
    }
}
