package WilliamMoreira;

import java.util.Scanner;

public class WMM01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM01 - Número positivo ou negativo *");
        System.out.println("***********************************");
        
        // --- CÓDIGO DA ATIVIDADE 01 ---
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        
        if (numero > 0) {
            System.out.println("O número " + numero + " é POSITIVO.");
        } else if (numero < 0) {
            System.out.println("O número " + numero + " é NEGATIVO.");
        } else {
            System.out.println("O número é ZERO.");
        }
        
        scanner.close();
        
        // --- FIM DO CÓDIGO DA ATIVIDADE 01 ---
    }
}