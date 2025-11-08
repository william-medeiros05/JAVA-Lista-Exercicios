package WilliamMoreira;

import java.util.Scanner;

public class WMM32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM32 - Tabuada de um número com do-while *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 32 ---

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o número para a tabuada: ");
        int numero = scanner.nextInt();
        
        System.out.println("\nTabuada de " + numero + " (do-while):");

        int i = 1;
        do {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
            i++;
        } while (i <= 10);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 32 ---
	}

}
