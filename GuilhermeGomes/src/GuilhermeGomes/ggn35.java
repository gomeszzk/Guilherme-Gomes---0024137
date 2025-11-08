package GuilhermeGomes;

import java.util.Scanner;

public class ggn35 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn35 - 35. Número positivo obrigatório");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int num;

        do {
            System.out.print("Digite um número positivo: ");
            num = sc.nextInt();
        } while (num <= 0);

        System.out.println("Número aceito: " + num);
        sc.close();
    }
}

