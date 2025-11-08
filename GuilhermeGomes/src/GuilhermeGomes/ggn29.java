package GuilhermeGomes;

import java.util.Scanner;

public class ggn29 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn29 - 29 Contar dígitos de um número");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número positivo: ");
        int num = sc.nextInt();

        int digitos = 0;

        while (num > 0) {
            num /= 10;
            digitos++;
        }

        System.out.println("O número tem " + digitos + " dígitos.");
        sc.close();
    }
}

