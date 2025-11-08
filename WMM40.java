package WilliamMoreira;

import java.util.Scanner;

public class WMM40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM40 - Ler números e mostrar o maior *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 40 ---

        Scanner scanner = new Scanner(System.in);
        int numero;
        int maior = Integer.MIN_VALUE; 
        
        System.out.println("Digite números positivos (digite um negativo para parar):");

        do {
            System.out.print("Número: ");
            numero = scanner.nextInt();
            
            if (numero >= 0) {
                if (numero > maior) {
                    maior = numero;
                }
            }
            
        } while (numero >= 0);

        if (maior == Integer.MIN_VALUE) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("O maior número positivo digitado foi: " + maior);
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 40 ---
	}

}
