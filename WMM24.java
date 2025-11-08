package WilliamMoreira;

import java.util.Scanner;

public class WMM24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: LUCAS DOS SANTOS BEZERRA - RA 0023304 *");
        System.out.println("* Classe LSB24 - Verificar se um número é positivo *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 24 ---

        Scanner scanner = new Scanner(System.in);
        int numero;
        
        do {
            System.out.print("Digite um número positivo: ");
            numero = scanner.nextInt();
            
            if (numero <= 0) {
                System.out.println("O número deve ser positivo. Tente novamente.");
            }
        } while (numero <= 0);

        System.out.println("Número positivo digitado com sucesso: " + numero);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 24 ---
	}

}
