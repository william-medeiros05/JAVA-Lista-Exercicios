package WilliamMoreira;

public class WMM28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // PARTE OBRIGATÓRIA
        System.out.println("***********************************");
        System.out.println("* Aluno: William Moreira de Medeiros - RA: 0024167 *");
        System.out.println("* Classe WMM28 - Soma dos pares entre 1 e 100 *");
        System.out.println("***********************************");

        // --- CÓDIGO DA ATIVIDADE 28 ---

        int soma = 0;
        int i = 2; // Começamos no primeiro par

        while (i <= 100) {
            soma += i;
            i += 2; // Pulamos para o próximo par
        }

        System.out.println("A soma de todos os números pares entre 1 e 100 é: " + soma);

        // --- FIM DO CÓDIGO DA ATIVIDADE 28 ---
	}

}
