package excepciones;

import java.util.Scanner;

public class ManejoExcepciones {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int numero;
		boolean correcto = false;

		while (!correcto) {
			try {
				System.out.print("Introduce un número entero: ");
				numero = Integer.parseInt(scan.nextLine());

				System.out.println("Has introducido el número: " + numero);
				correcto = true;

			} catch (NumberFormatException e) {
				System.out.println("Error: debes introducir un número entero. Inténtalo de nuevo.");
			}
		}

		scan.close();
	}
}

/*

try {

	// Instrucciones cuando no hay una excepción

} catch (TypeException ex) {

	// Instrucciones cuando se produce una excepcion

} finally {

	// Instruciones que se ejecutan, tanto si hay como sino hay excepciones

}
*/