package GuilhermeGomes;

import java.util.Scanner;

public class ggn20 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn20 - 20.Números de Fibonacci (n termos)");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos termos da sequência de Fibonacci deseja ver? ");
        int n = sc.nextInt();

        int a = 0, b = 1;

        System.out.print("Sequência de Fibonacci: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int proximo = a + b;
            a = b;
            b = proximo;
        }

        sc.close();
    }
}
