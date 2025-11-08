package WilliamMoreira;

import java.util.Scanner;

public class WMM22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM22 - Soma de números até digitar zero *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 22 ---

        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int numero;
        
        System.out.println("Digite números para somar (digite 0 para parar):");

        do {
            System.out.print("Número: ");
            numero = scanner.nextInt();
            soma += numero;
        } while (numero != 0);

        System.out.println("A soma total é: " + soma);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 22 ---
	}

}
