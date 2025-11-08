package GuilhermeGomes;

import java.util.Scanner;

public class ggn40 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn40 -Ler números e mostrar o maior (até digitar negativo)");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int num;
        int maior = Integer.MIN_VALUE;

        do {
            System.out.print("Digite um número (negativo para sair): ");
            num = sc.nextInt();

            if (num >= 0 && num > maior) {
                maior = num;
            }

        } while (num >= 0);

        if (maior == Integer.MIN_VALUE) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("O maior número digitado foi: " + maior);
        }

        sc.close();
    }
}
