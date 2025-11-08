package WilliamMoreira;

import java.util.Scanner;

public class WMM10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM10 - Ano bissexto *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 10 ---

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um ano (ex: 2024): ");
        int ano = scanner.nextInt();

        boolean eBissexto = (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);

        if (eBissexto) {
            System.out.println("O ano " + ano + " É bissexto.");
        } else {
            System.out.println("O ano " + ano + " NÃO é bissexto.");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 10 ---
	}

}
