package WilliamMoreira;

import java.util.Scanner;

public class WMM39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM39 - Validar número entre 1 e 5 *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 39 ---

        Scanner scanner = new Scanner(System.in);
        int numero;
        
        do {
            System.out.print("Digite um número entre 1 e 5: ");
            
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
                
                if (numero < 1 || numero > 5) {
                    System.out.println("Valor fora do intervalo. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next(); 
                numero = 0; // Garante que o loop continue
            }
            
        } while (numero < 1 || numero > 5);

        System.out.println("Número válido digitado: " + numero);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 39 ---
	}

}
