package WilliamMoreira;

import java.util.Scanner;

public class WMM30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	      // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM30 - Menu até escolher sair *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 30 ---

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;
        
        do {
            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Cadastro");
            System.out.println("2. Consulta");
            System.out.println("3. Relatório");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); 
                
                switch (opcao) {
                    case 1:
                        System.out.println("Opção 1 selecionada: Iniciando Cadastro...");
                        break;
                    case 2:
                        System.out.println("Opção 2 selecionada: Iniciando Consulta...");
                        break;
                    case 3:
                        System.out.println("Opção 3 selecionada: Gerando Relatório...");
                        break;
                    case 4:
                        System.out.println("Saindo do sistema. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        break;
                }
            } else {
                System.out.println("Entrada inválida. Digite um número.");
                scanner.nextLine(); 
            }
            
        } while (opcao != 4);

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 30 ---
	}

}
