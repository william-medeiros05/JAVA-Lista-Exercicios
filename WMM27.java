package WilliamMoreira;

import java.util.Scanner;

public class WMM27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM27 - Quantidade de números ímpares digitados *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 27 ---

        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        int impares = 0;
        final int TOTAL_NUMEROS = 10;
        
        System.out.println("Digite " + TOTAL_NUMEROS + " números:");

        while (contador < TOTAL_NUMEROS) {
            System.out.print("Número " + (contador + 1) + ": ");
            int numero = scanner.nextInt();
            
            if (numero % 2 != 0) {
                impares++;
            }
            
            contador++;
        }

        System.out.println("\nDos " + TOTAL_NUMEROS + " números digitados, " + impares + " são ímpares.");

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 27 ---
    }
	}


