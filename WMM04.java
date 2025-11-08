package WilliamMoreira;

import java.util.Scanner;

public class WMM04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM04 - Pode votar? *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 04 ---

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a idade da pessoa: ");
        int idade = scanner.nextInt();

        if (idade >= 16) {
            System.out.println("Com " + idade + " anos, a pessoa PODE votar.");
        } else {
            System.out.println("Com " + idade + " anos, a pessoa NÃO PODE votar.");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 04 ---
	}

}
