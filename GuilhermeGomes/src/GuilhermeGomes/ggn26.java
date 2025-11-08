package GuilhermeGomes;

import java.util.Scanner;

public class ggn26 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn26 - 26 Número primo com while.");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        if (num <= 1) {
            System.out.println("Não é primo.");
        } else {
            int i = 2;
            boolean primo = true;

            while (i <= Math.sqrt(num)) {
                if (num % i == 0) {
                    primo = false;
                    break;
                }
                i++;
            }

            if (primo)
                System.out.println(num + " é primo.");
            else
                System.out.println(num + " não é primo.");
        }

        sc.close();
    }
}
