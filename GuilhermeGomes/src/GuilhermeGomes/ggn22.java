package GuilhermeGomes;

import java.util.Scanner;

public class ggn22 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn22 - 22 Soma de números até digitar zero");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        int num;

        System.out.println("Digite números para somar (0 encerra):");

        while (true) {
            num = sc.nextInt();
            if (num == 0) {
                break;
            }
            soma += num;
        }

        System.out.println("A soma total é: " + soma);
        sc.close();
    }
}
