package Exe5;

public class SomaImposto {

	public static double somaImposto(double taxaImposto, double custo) {

		double novoCusto = custo * (1 + taxaImposto / 100.0);

		return novoCusto;
	}

	public static void main(String[] args) {

		System.out.println("--- Teste da Função somaImposto ---");

		double precoOriginal = 100.00;
		double taxa = 15.0;

		System.out.println("Custo Original: R$ " + precoOriginal);
		System.out.println("Taxa de Imposto: " + taxa + "%");

		double custoFinal = somaImposto(taxa, precoOriginal);

		System.out.println("Custo Final (com imposto): R$ " + custoFinal);

	}
}