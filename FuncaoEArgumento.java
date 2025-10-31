package Exe4;

import java.util.Scanner;

public class FuncaoEArgumento {

	public static char verificarSinal() {

		Scanner scannerInterno = new Scanner(System.in);

		System.out.print("Digite um número inteiro: ");

		int numero = scannerInterno.nextInt();

		scannerInterno.close();

		if (numero > 0) {

			return 'P';
		} else {

			return 'N';
		}
	}

	public static void main(String[] args) {

		System.out.println("Teste do Verificador de Sinal");

		char resultado = verificarSinal();

		System.out.println("Resultado retornado pela função: " + resultado);

		if (resultado == 'P') {
			System.out.println("Conclusão: O número digitado foi POSITIVO.");
		} else {
			System.out.println("Conclusão: O número digitado foi ZERO ou NEGATIVO.");
		}

	}
}
