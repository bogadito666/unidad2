package ejercicio6;

import java.util.Scanner;

public class ejercisio6 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
		int respuesta = 0;

		int puntaje = 0;
		int mejorPuntaje = 0;
		
		while (respuesta != 3){
		System.out.println("1_Registrar puntaje 📥");
		System.out.println("2_Mostrar mejor puntaje 👑");
		System.out.println("3_Salir 🚪");
		respuesta = entrada.nextInt();
		 
	
		
	
		switch (respuesta) {
		case 1: 
		System.out.println("cual es su puntaje");
		puntaje = entrada.nextInt();
		if  (mejorPuntaje <= 0) {
				
			System.err.println("el puntaje esta mal hacelo de nuevo");
			puntaje = entrada.nextInt();
		}
		
		if (puntaje > mejorPuntaje){
			mejorPuntaje = puntaje;	
		}
		
			break;
			
		case 2: 
			System.out.println("el mejor puntaje es de  " + mejorPuntaje);
			
			break;
			
		case 3 :
			System.out.println("adios");
		default:

		}
		}
	}
}


