package WilliamMoreira;

import java.util.Scanner;

public class WMM37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM37 - Soma até o número ser múltiplo de 10 *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 37 ---

        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int numero;
        
        System.out.println("Digite números para somar (o loop para ao digitar um múltiplo de 10):");

        do {
            System.out.print("Número: ");
            numero = scanner.nextInt();
            soma += numero;
        } while (numero % 10 != 0);

        System.out.println("Foi digitado um múltiplo de 10.");
        System.out.println("A soma total dos números inseridos (incluindo o múltiplo de 10) é: " + soma);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 37 ---
	}

}
