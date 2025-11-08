package WilliamMoreira;

import java.util.Scanner;

public class WMM23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM23 - Senha correta *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 23 ---

        Scanner scanner = new Scanner(System.in);
        final String SENHA_CORRETA = "java123";
        String senhaDigitada = "";
        
        System.out.println("--- Login ---");

        while (!senhaDigitada.equals(SENHA_CORRETA)) {
            System.out.print("Digite a senha: ");
            senhaDigitada = scanner.nextLine();
            //senha: java123	
            if (!senhaDigitada.equals(SENHA_CORRETA)) {
                System.out.println("Senha incorreta. Tente novamente.");
            }
        }

        System.out.println("Acesso concedido! Bem-vindo.");

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 23 ---
	}

}
