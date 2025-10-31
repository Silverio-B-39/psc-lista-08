package Exe1;

import java.util.Scanner;

public class ProgramaParaImprimir1 {

	public static void imprimirPadrao(int n) {

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= i; j++) {

				System.out.print(i + " ");
			}

			System.out.println();
		}

	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Digite o valor de N (número de linhas): ");

		int n = scanner.nextInt();

		if (n > 0) {
			System.out.println("\nPadrão Numérico até a " + n + "-ésima linha");

			imprimirPadrao(n);

		} else {
			System.out.println("O número precisa ser positivo (N > 0).");
		}

		scanner.close();
	}
}