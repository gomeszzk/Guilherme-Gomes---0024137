package GuilhermeGomes;

import java.util.Scanner;

public class ggn23 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn23 - 23 Senha correta.");
    	System.out.println("***************************************************************************************************************");
        Scanner sc = new Scanner(System.in);
        String senhaCorreta = "1234";
        String senha = "";

        while (!senha.equals(senhaCorreta)) {
            System.out.print("Digite a senha: ");
            senha = sc.nextLine();
        }

        System.out.println("Senha correta! Acesso liberado");
        
        sc.close();
    }
}
