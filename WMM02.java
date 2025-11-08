package WilliamMoreira;

import java.util.Scanner;

public class WMM02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM02 - Par ou ímpar *");
        System.out.println("***********************************");
        
        // --- CÓDIGO DA ATIVIDADE 02 ---
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        
        if (numero % 2 == 0) {
            System.out.println("O número " + numero + " é PAR.");
        } else {
            System.out.println("O número " + numero + " é ÍMPAR.");
        }
        
        scanner.close();
        
        // --- FIM DO CÓDIGO DA ATIVIDADE 02 ---
	}

}
