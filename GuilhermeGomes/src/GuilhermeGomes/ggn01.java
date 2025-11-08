package GuilhermeGomes;

import java.util.Scanner;


public class ggn01 {
	
    public static void main(String[] args) {
    	
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn01 - Número positivo ou negativo");
    	System.out.println("***************************************************************************************************************");
    	
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        if (num > 0) {
        	
            System.out.println("O número é positivo.");
            
        } else if (num < 0) {
        	
            System.out.println("O número é negativo.");
            
        } else {
        	
            System.out.println("O número é zero.");
            
        }

        sc.close();
    }
}
