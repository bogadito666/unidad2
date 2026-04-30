package ejercicio1;

import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int EntradaPuntaje = 0;
 		int puntajeMaximo = 0;
		int opcion = 0;
		do {
			System.out.println("---------------------------");
			System.out.println("ingrese el numero");
			System.out.println("1_Registrar puntaje 📥");
			System.out.println("2_Mostrar mejor puntaje 👑");
			System.out.println("3_Salir 🚪");
			System.err.println("entrar :");
			System.out.println("---------------------------");
			opcion = entrada.nextInt();
			
			if (opcion == 1) {
				// Registro de puntaje mas alto
				System.out.println("ingrece su puntaje :");
               EntradaPuntaje = entrada.nextInt();
				
				
			} else if (opcion == 2) {
				// Mostrar puntaje mas alto
				
				
				
				if (EntradaPuntaje > puntajeMaximo) {
					puntajeMaximo = EntradaPuntaje;
				}
			   System.out.println("el puntaje mas alto :"+puntajeMaximo);
				
			} else if (opcion == 3) {
				// Salir
				System.out.println("a finalisado adios ");
				
			} else {
				System.out.println("Opcion incorrecta.");
			}

		} while (opcion != 3);

		
	}

}
