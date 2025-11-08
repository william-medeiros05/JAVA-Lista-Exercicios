package WilliamMoreira;

import java.util.Scanner;

public class WMM06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM06 - Múltiplo de 3 e/ou 5 *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 06 ---

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número " + numero + " é múltiplo de 3 E de 5.");
        } 
        else if (numero % 3 == 0) {
            System.out.println("O número " + numero + " é múltiplo apenas de 3.");
        } 
        else if (numero % 5 == 0) {
            System.out.println("O número " + numero + " é múltiplo apenas de 5.");
        } 
        else {
            System.out.println("O número " + numero + " não é múltiplo de 3 nem de 5.");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 06 ---
	}

}
