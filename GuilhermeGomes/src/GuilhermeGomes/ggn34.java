package GuilhermeGomes;

import java.util.Scanner;

public class ggn34 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn34 - 34. Pedir senha até acertar");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        String senha;

        do {
            System.out.print("Digite a senha: ");
            senha = sc.nextLine();
        } while (!senha.equals("1111"));

        System.out.println("Acesso liberado!");
        sc.close();
    }
}
