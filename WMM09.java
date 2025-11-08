package WilliamMoreira;

import java.util.Scanner;

public class WMM09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA 0024167 *");
        System.out.println("* Classe WMM09 - Ordem crescente (três números) *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 09 ---

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número (A): ");
        int a = scanner.nextInt();

        System.out.print("Digite o segundo número (B): ");
        int b = scanner.nextInt();

        System.out.print("Digite o terceiro número (C): ");
        int c = scanner.nextInt();

        System.out.print("Os números em ordem crescente são: ");

        // Verifica qual é a primeira posição (o menor número)
        if (a <= b && a <= c) {
            // A é o menor. Compara B e C para a segunda e terceira posições.
            if (b <= c) {
                System.out.println(a + ", " + b + ", " + c);
            } else {
                System.out.println(a + ", " + c + ", " + b);
            }
        } 
        else if (b <= a && b <= c) {
            // B é o menor. Compara A e C para a segunda e terceira posições.
            if (a <= c) {
                System.out.println(b + ", " + a + ", " + c);
            } else {
                System.out.println(b + ", " + c + ", " + a);
            }
        } 
        else { // Se A não é o menor e B não é o menor, C é o menor.
            // C é o menor. Compara A e B para a segunda e terceira posições.
            if (a <= b) {
                System.out.println(c + ", " + a + ", " + b);
            } else {
                System.out.println(c + ", " + b + ", " + a);
            }
        }

        scanner.close();

        // --- FIM DO CÓDIGO DA ATIVIDADE 09 ---
	}

}
