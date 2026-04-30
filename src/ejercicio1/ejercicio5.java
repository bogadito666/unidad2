package ejercicio1;

import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		int cantPartidos = 0;
		int goles = 0;
		int golesTotales =0 ;
		System.out.println(" ingrece la cantida de partidos que habra: ");

		cantPartidos = entrada.nextInt();

		for (int i = 0; i < cantPartidos; i++) {

			System.out.println("ahora la cantidad de goles:");

			goles = entrada.nextInt();

			golesTotales += goles;

		}

		double promedio = (double) golesTotales / (double) cantPartidos ;
		System.out.println("goles totales " + golesTotales);
		System.out.println("partidos jugados " + cantPartidos);
		System.out.println("Promedio " + promedio);

	}

}
