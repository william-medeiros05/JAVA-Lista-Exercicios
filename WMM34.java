package WilliamMoreira;

import java.util.Scanner;

public class WMM34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: LUCAS DOS SANTOS BEZERRA - RA 0023304 *");
        System.out.println("* Classe LSB34 - Pedir senha até acertar *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 34 ---

        Scanner scanner = new Scanner(System.in);
        final int SENHA_CORRETA = 1111;
        int senhaDigitada;
        
        System.out.println("--- Login (do-while) ---");
        //SENHA 1111	
        do {
            System.out.print("Digite a senha: ");
            
            if (scanner.hasNextInt()) {
                senhaDigitada = scanner.nextInt();
                
                if (senhaDigitada != SENHA_CORRETA) {
                    System.out.println("Senha incorreta. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida. Digite apenas números.");
                scanner.next(); 
                senhaDigitada = 0; // Garante que o loop continue
            }
            
        } while (senhaDigitada != SENHA_CORRETA);

        System.out.println("Acesso liberado!");

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 34 ---
	}

}
