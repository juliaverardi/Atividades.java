package aula03Variaveis;

import java.util.Scanner;

public class Atividade_02 {
	public static void main(String[] args) {
		double valorLitro, distancia, consumoMedio;
		double litrosGastos, custoTotal;

		Scanner ler = new Scanner(System.in);

		System.out.println("Digite o valor do litro da gasolina:");
		valorLitro = ler.nextDouble();

		System.out.println("Digite a distancia percorrida (km):");
		distancia = ler.nextDouble();
		
		System.out.println("Digite o consumo medio do veiculo (km por litro):");
		 consumoMedio = ler.nextDouble();
		 
		litrosGastos = distancia / consumoMedio;
		custoTotal = litrosGastos * valorLitro;
		
		System.out.println("Quantidade total de litros gastos: " + litrosGastos);
		System.out.println("Custo total com combustivel: R$ " + custoTotal);
		
		ler.close(); 
		
		
		
	}
}
