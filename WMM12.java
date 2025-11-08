package WilliamMoreira;

import java.util.Scanner;

public class WMM12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM12 - Tabuada de um número *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 12 ---

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o número para a tabuada: ");
        int numero = scanner.nextInt();
        
        System.out.println("\nTabuada de " + numero + ":");

        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 12 ---
	}

}
