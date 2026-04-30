package unidad2;

import java.util.Iterator;
import java.util.Scanner;

public class ejercisio7 {

	public static void main(String[] args) {
          
		try (Scanner entrada = new Scanner(System.in)) {
			String nombreStock ="";
			System.out.println(" ahora la cantidad que ingresara ");
			int cantidadDatos = entrada.nextInt();
			int cantidadProductos = 0 ;  
			
			for (int i = 0; i < cantidadDatos; i++) {
				System.out.println(" ingrese el nombre que quiere que tenga el producto ");
				nombreStock = entrada.next();
				// Validación: Mientras el nombre esté vacío o solo tenga espacios, repite la petición
			    while (nombreStock.isBlank()) {
			        System.err.println("Error: El nombre no puede quedar vacío. Inténtelo de nuevo:");
			        nombreStock = entrada.nextLine();
			    }
				
				System.out.println(" Cuantos productos? ");
				cantidadProductos = entrada.nextInt();
				while (cantidadProductos < 0 ) {
			        System.err.println("Error: a. Ingrese un valor mayor a 0:");
			        cantidadProductos = entrada.nextInt();
			    }
				
				if (cantidadProductos < 5) {

					System.out.println(" cuidado su cantidad es menor que 5 , intentelo denuevo");

				}
			}

			System.out.println("Nombre del ultimo producto: " + nombreStock );
			System.out.println("Cantidad del último producto: " + cantidadProductos);
		}
	}

}
