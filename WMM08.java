package WilliamMoreira;

import java.util.Scanner;

public class WMM08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM08 - Login simples *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 08 ---

        Scanner scanner = new Scanner(System.in);

        // Credenciais fixas (que estão "cadastradas" no sistema)
        final String USUARIO_CORRETO = "admin";
        final String SENHA_CORRETA = "12345";

        System.out.println("--- Sistema de Login ---");
        
        System.out.print("Usuário: ");
        String usuarioDigitado = scanner.nextLine();

        System.out.print("Senha: ");
        String senhaDigitada = scanner.nextLine();

        // Verifica se o usuário E a senha estão corretos (usando .equals() e &&)
        if (usuarioDigitado.equals(USUARIO_CORRETO) && senhaDigitada.equals(SENHA_CORRETA)) {
            System.out.println("Login bem-sucedido! Bem-vindo(a)!");
        } else {
            System.out.println("Falha no login. Usuário ou senha incorretos.");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 08 ---
	}

}
