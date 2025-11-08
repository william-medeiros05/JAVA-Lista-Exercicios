package WilliamMoreira;

import java.util.Scanner;

public class WMM03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	      
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM03 - Maior de dois números *");
        System.out.println("***********************************");
        
        // --- CÓDIGO DA ATIVIDADE 03 ---
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();
        
        if (num1 > num2) {
            System.out.println("O maior número é: " + num1);
        } else if (num2 > num1) {
            System.out.println("O maior número é: " + num2);
        } else {
            System.out.println("Os números são iguais.");
        }
        
        scanner.close();
        
        // --- FIM DO CÓDIGO DA ATIVIDADE 03 ---
	}

}
