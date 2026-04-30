package ejercicio1;

import java.util.Scanner;

public class ejercisio2 {

	    public static void main(String[] args) { 
		Scanner entrada = new Scanner (System.in);
			
		System.out.println("ingrese su nombre porfa : ");
		String nombreUsuarion = entrada.next();
			
			
		System.out.println(" ahora la cantidad de miciones");
		int cantidadMiciones = entrada.nextInt();
		
		
		String rangoDesarrollador ;
		
		if (cantidadMiciones == 0) {
			// Novato
			rangoDesarrollador = "Jugador novato 🐣";
		 }
		else if (cantidadMiciones >= 1 && cantidadMiciones <=5) {
			// Promesa
			rangoDesarrollador = " Jugador principiante 🛡️";
		}
		 else if (cantidadMiciones >= 6 && cantidadMiciones <=15) {
			// Desarrollador Pro
			 rangoDesarrollador = "Jugador experimentado ⚔️";
		} 
		else if (cantidadMiciones >= 15) { 
			// Dueño de Estudio
			rangoDesarrollador = " Jugador veterano 👑";
		}
		else {
			rangoDesarrollador = "VALOR INCORRECTO";
		}
		
		System.out.println("Usuario : "+nombreUsuarion);
		System.out.println("miciones:"+cantidadMiciones);
		System.out.println("su rango es :"+rangoDesarrollador);
		
		
		{
		
		
	}
		



		
		
		
		

	}

}
