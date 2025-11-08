package WilliamMoreira;

import java.util.Scanner;

public class WMM05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM05 - Notas e aprovação *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 05 ---

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a primeira nota (N1): ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota (N2): ");
        double nota2 = scanner.nextDouble();

        // Cálculo da média
        double media = (nota1 + nota2) / 2.0;

        System.out.println("Média final: " + media);

        // Estrutura de decisão para aprovação
        if (media >= 7.0) {
            System.out.println("Aluno APROVADO!");
        } else {
            System.out.println("Aluno REPROVADO!");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 05 ---
	}

}
