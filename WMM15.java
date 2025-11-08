package WilliamMoreira;

import java.util.Scanner;

public class WMM15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM15 - Fatorial de um número *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 15 ---

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro não negativo: ");
        int numero = scanner.nextInt();
        
        long fatorial = 1; // Usar long para suportar fatoriais maiores
        
        if (numero < 0) {
            System.out.println("Fatorial não é definido para números negativos.");
        } else if (numero == 0) {
            System.out.println("O fatorial de 0 é 1.");
        } else {
            for (int i = 1; i <= numero; i++) {
                fatorial *= i; // Equivalente a: fatorial = fatorial * i;
            }
            System.out.println("O fatorial de " + numero + " é: " + fatorial);
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 15 ---
	}

}
