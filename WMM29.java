package WilliamMoreira;

import java.util.Scanner;

public class WMM29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM29 - Contar dígitos de um número *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 29 ---

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro positivo: ");
        int numeroOriginal = scanner.nextInt();
        
        int numero = Math.abs(numeroOriginal); 
        int contadorDigitos = 0;

        if (numero == 0) {
            contadorDigitos = 1;
        } else {
            while (numero > 0) {
                numero /= 10; 
                contadorDigitos++;
            }
        }
        
        System.out.println("O número " + numeroOriginal + " tem " + contadorDigitos + " dígitos.");

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 29 ---
	}

}
