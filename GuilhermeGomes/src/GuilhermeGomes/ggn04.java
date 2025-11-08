package GuilhermeGomes;

import java.util.Scanner;

public class ggn04 {
    public static void main(String[] args) {
       	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn04 - Pode votar?");
    	System.out.println("***************************************************************************************************************");
    	
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade >= 16) {
            System.out.println("Você pode votar!");
        } else {
            System.out.println("Você ainda não pode votar.");
        }

        sc.close();
    }
}

