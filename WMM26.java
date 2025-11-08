package WilliamMoreira;

import java.util.Scanner;

public class WMM26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM26 - Número primo com while *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 26 ---

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        
        if (numero <= 1) {
            System.out.println("O número " + numero + " não é primo.");
            scanner.close();
            return;
        }

        boolean ePrimo = true;
        int i = 2; 
        
      
        while (i < numero) {
            if (numero % i == 0) {
                ePrimo = false;
                break; 
            }
            i++;
        }

        if (ePrimo) {
            System.out.println("O número " + numero + " É primo.");
        } else {
            System.out.println("O número " + numero + " NÃO é primo.");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 26 ---
	}

}
