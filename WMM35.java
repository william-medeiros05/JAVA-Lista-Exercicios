package WilliamMoreira;

import java.util.Scanner;

public class WMM35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM35 - Número positivo obrigatório *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 35 ---

        Scanner scanner = new Scanner(System.in);
        double numero;
        
        do {
            System.out.print("Digite um número positivo (maior que 0): ");
            
            if (scanner.hasNextDouble()) {
                numero = scanner.nextDouble();
                
                if (numero <= 0) {
                    System.out.println("Número inválido. Deve ser maior que zero.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número.");
                scanner.next(); 
                numero = -1; // Mantém a condição do loop verdadeira
            }
            
        } while (numero <= 0);

        System.out.println("Número positivo aceito: " + numero);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 35 ---
	}

}
