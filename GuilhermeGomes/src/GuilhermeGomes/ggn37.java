package GuilhermeGomes;

import java.util.Scanner;

public class ggn37 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn37 - 37. Soma até o número ser múltiplo de 10");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int num, soma = 0;

        do {
            System.out.print("Digite um número: ");
            num = sc.nextInt();
            soma += num;
        } while (num % 10 != 0);

        System.out.println("Soma total dos números digitados: " + soma);
        sc.close();
    }
}
