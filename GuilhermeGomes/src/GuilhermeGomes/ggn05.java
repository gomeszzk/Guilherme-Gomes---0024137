package GuilhermeGomes;

import java.util.Scanner;

public class ggn05 {
    public static void main(String[] args) {
    	
       	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn05 - Notas e aprovação");
    	System.out.println("***************************************************************************************************************");
    	
    	
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite a nota 1: ");
        
        double n1 = sc.nextDouble();
        
        System.out.print("Digite a nota 2: ");
        
        double n2 = sc.nextDouble();
        
        double media = (n1 + n2) / 2;

        if (media >= 7) {
        	
            System.out.println("Aprovado! Média: " + media);
            
        } else {
        	
            System.out.println("Reprovado. Média: " + media);
        }

        sc.close();
    }
}

