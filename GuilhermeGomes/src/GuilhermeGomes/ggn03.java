package GuilhermeGomes;

import java.util.Scanner;

public class ggn03 {
    public static void main(String[] args) {
       	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn03 - Maior de dois números");
    	System.out.println("***************************************************************************************************************");
    	
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("O maior número é: " + a);
        } else if (b > a) {
            System.out.println("O maior número é: " + b);
        } else {
            System.out.println("Os números são iguais.");
        }

        sc.close();
    }
}
