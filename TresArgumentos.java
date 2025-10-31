package Exe3;

import java.util.Scanner;

public class TresArgumentos {

	public static int somarTresNumeros(int num1, int num2, int num3) {

		int resultado = num1 + num2 + num3;
		return resultado;

	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Digite o primeiro número: ");
		int a = scanner.nextInt();

		System.out.print("Digite o segundo número: ");
		int b = scanner.nextInt();

		System.out.print("Digite o terceiro número: ");
		int c = scanner.nextInt();

		int soma = somarTresNumeros(a, b, c);

		System.out.println("Argumentos fornecidos: " + a + ", " + b + ", " + c);
		System.out.println("A soma dos três argumentos é: " + soma);

		scanner.close();
	}
}
