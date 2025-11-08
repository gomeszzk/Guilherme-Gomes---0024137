package GuilhermeGomes;

import java.util.Scanner;

public class ggn02 {
	
    public static void main(String[] args) {
       	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn02 - Par ou ímpar");
    	System.out.println("***************************************************************************************************************");
    	
    	
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        
        int num = sc.nextInt();

        if (num % 2 == 0) {
        	
            System.out.println("O número é par.");
            
        } else {
        	
            System.out.println("O número é ímpar.");
            
        }

        sc.close();
    }
}

