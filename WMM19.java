package WilliamMoreira;

import java.util.Scanner;

public class WMM19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM19 - Verificar se um número é primo *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 19 ---

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        
        if (numero <= 1) {
            System.out.println("O número " + numero + " não é primo.");
            scanner.close();
            return;
        }

        boolean ePrimo = true;

       
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                ePrimo = false;
                break; 
            }
        }

        if (ePrimo) {
            System.out.println("O número " + numero + " É primo.");
        } else {
            System.out.println("O número " + numero + " NÃO é primo.");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 19 ---
	}

}
