package WilliamMoreira;

import java.util.Scanner;

public class WMM07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM07 - Triângulo válido *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 07 ---

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o comprimento do Lado A: ");
        double ladoA = scanner.nextDouble();

        System.out.print("Digite o comprimento do Lado B: ");
        double ladoB = scanner.nextDouble();

        System.out.print("Digite o comprimento do Lado C: ");
        double ladoC = scanner.nextDouble();

        // Variável booleana que armazena o resultado da condição de existência
        boolean eTriangulo = (ladoA < ladoB + ladoC) && 
                             (ladoB < ladoA + ladoC) && 
                             (ladoC < ladoA + ladoB);

        if (eTriangulo) {
            System.out.println("Com as medidas fornecidas, É POSSÍVEL formar um triângulo.");
        } else {
            System.out.println("Com as medidas fornecidas, NÃO É POSSÍVEL formar um triângulo.");
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 07 ---
	}

}
