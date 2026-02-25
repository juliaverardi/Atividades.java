package aula03Variaveis;


import java.util.Scanner;

public class Atividade_01 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double fahrenheit, Celsius;

		System.out.println("Bem vindo ao conversor");
		System.out.println("Digite a temperatura em Fahrenheit:");
		fahrenheit = ler.nextDouble();

		Celsius = (fahrenheit - 32) * 5 / 9;
		System.out.println("Temperatura em Celsius: " + Celsius);

		ler.close();

	}
}
