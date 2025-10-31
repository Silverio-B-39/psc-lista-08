package Exe6;

import java.util.Scanner;

public class ConverterNotacao {

	public static char obterPeriodo(int horas24) {
		if (horas24 >= 0 && horas24 < 12) {

			return 'A';
		} else {

			return 'P';
		}
	}

	public static int obterHoras12(int horas24) {
		if (horas24 == 0 || horas24 == 12) {

			return 12;
		} else if (horas24 > 12) {

			return horas24 - 12;
		} else {

			return horas24;
		}
	}

	public static void exibirResultado(int horas12, int minutos, char periodo) {
		System.out.println("Hora convertida: " + horas12 + ":" + minutos + " " + periodo + ".M.");
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String continuar = "s";

		System.out.println("--- Conversor de Horas 24h para 12h (Simples) ---");

		while (continuar.equalsIgnoreCase("s")) {

			System.out.print("\nDigite as horas (0 a 23): ");
			int horas24 = scanner.nextInt();

			System.out.print("Digite os minutos (0 a 59): ");
			int minutos = scanner.nextInt();

			int horas12 = obterHoras12(horas24);

			char periodo = obterPeriodo(horas24);

			exibirResultado(horas12, minutos, periodo);

			System.out.print("\nDeseja realizar outra conversão? (s/n): ");
			continuar = scanner.next();
		}

		System.out.println("\nPrograma encerrado.");
		scanner.close();
	}
}