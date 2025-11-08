package GuilhermeGomes;

public class ggn28 {
    public static void main(String[] args) {
    	System.out.println("***************************************************************************************************************");
    	System.out.println("*Aluno Guilherme Gomes Nunes - 0024137");
    	System.out.println("*Classe ggn28 - 28 Soma dos pares entre 1 e 100.");
    	System.out.println("***************************************************************************************************************");
        int soma = 0;
        int i = 2;

        while (i <= 100) {
            soma += i;
            i += 2;
        }

        System.out.println("A soma dos números pares de 1 a 100 é: " + soma);
    }
}
