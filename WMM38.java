package WilliamMoreira;

import java.util.Scanner;

public class WMM38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM38 - Confirmar saída com 's' *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 38 ---

        Scanner scanner = new Scanner(System.in);
        String sair;
        
        do {
            System.out.println("\n--- APLICAÇÃO EM EXECUÇÃO ---");
            System.out.println("Realizando alguma tarefa...");
            
            System.out.print("Deseja sair da aplicação? (s/n): ");
            sair = scanner.nextLine().toLowerCase(); 
            
        } while (!sair.equals("s"));

        System.out.println("Aplicação encerrada.");

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 38 ---
	}

}
