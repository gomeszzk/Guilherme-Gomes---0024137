package GuilhermeGomes;

import java.util.Scanner;

public class ggn39 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn39 - 39. Validar número entre 1 e 5");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        int num;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            num = sc.nextInt();
        } while (num < 1 || num > 5);

        System.out.println("Número válido: " + num);
        sc.close();
    }
}
