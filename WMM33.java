package WilliamMoreira;

import java.util.Scanner;

public class WMM33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM33 - Menu com opção de sair *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 33 ---

        Scanner scanner = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            
            switch (opcao) {
                case 1:
                    System.out.println("Você escolheu a mensagem!");
                    break;
                case 2:
                    System.out.println("Saindo do programa. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        } while (opcao != 2);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 33 ---
	}

}
