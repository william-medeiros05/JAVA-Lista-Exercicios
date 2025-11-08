package WilliamMoreira;

import java.util.Scanner;

public class WMM20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM20 - Números de Fibonacci (n termos) *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 20 ---

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite quantos termos de Fibonacci deseja (N): ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("N deve ser um número positivo.");
            scanner.close();
            return;
        }
        
        long a = 0; 
        long b = 1; 
        long proximo;
        
        System.out.println("\nOs primeiros " + n + " termos da sequência de Fibonacci:");

        for (int i = 1; i <= n; i++) {
            System.out.print(a);
            if (i < n) {
                System.out.print(", ");
            }
            
            proximo = a + b;
            a = b;
            b = proximo;
        }
        System.out.println(); 

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 20 ---
	}

}
