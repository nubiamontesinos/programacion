package dam_guys;

import java.util.Random;
import java.util.Scanner;

public class DamGuys {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		// Pedimos número de concursantes
		System.out.println("DAM Guys: El profe se divierte haciendo un programa que mata alumnos");
		System.out.println("¿Cuántos concursantes quieres?");
		byte nConcursantes = Byte.parseByte(sc.nextLine());
		String[] nombreConcursantes = new String[nConcursantes];

		// Pedimos el nombre de todos los concursantes
		for (byte i = 0; i < nombreConcursantes.length; i++) {
			System.out.println("Dime el nombre del concursante " + (i + 1) + " de " + nombreConcursantes.length);
			nombreConcursantes[i] = sc.nextLine();
		}

		// Declaramos e inicializamos los cuatro arrays de caracteristicas
		boolean[] profeMeTieneMania = new boolean[nConcursantes];
		float[] alturaConcursantes = new float[nConcursantes];
		short[] añoNacimientoConcursantes = new short[nConcursantes];
		// Habilidades : r -> rapido, l -> listo, f -> friki, d -> divertido, t -> torpe
		char[] habilidadConcursantes = new char[nConcursantes];

		String habilidades = "rlfdt";
		for (byte i = 0; i < nConcursantes; i++) {
			profeMeTieneMania[i] = r.nextBoolean();
			alturaConcursantes[i] = r.nextInt(145, 230) / 100f;
			añoNacimientoConcursantes[i] = (short) r.nextInt(1970, 2007);
			habilidadConcursantes[i] = habilidades.charAt(r.nextInt(habilidades.length()));
		}

		// Pregunta si quiere imprimir todos los personajes
		System.out.println("¿Quieres imprimir los datos de todos los concursantes?");
		String imprimirTodosOpcion = sc.nextLine().trim().toLowerCase();

		if (imprimirTodosOpcion.startsWith("s")) {
			System.out.println(Funciones.imprimeTodosLosPersonajes(nombreConcursantes, profeMeTieneMania,
					alturaConcursantes, añoNacimientoConcursantes, habilidadConcursantes));
		}

		// Imprimir menú y seleccionar opción
		char opcionMenu = ' ';
		while (opcionMenu != 's' || Funciones.cuentaPersonajesVivos(nombreConcursantes) > 1) {
			// menú con opciones
			System.out.println("Juego DAM Guys. Elige una acción: " + "\ns - Salir" + "\ni - Imprimir a un personaje"
					+ "\nt - Imprimir a todos los personajes"
					+ "\nc - Eliminar a un personaje porque su nombre contenga un substring"
					+ "\nm - Eliminar a un personaje según si el proesor le tiene manía"
					+ "\na - Eliminar a un personaje según su altura"
					+ "\nn - Eliminar a un personaje según su año de nacimiento"
					+ "\nh - Eliminar a un personaje según su habilidad");
			// Creo la variable entrada para que si no se escribe nada y se pulse intro
			// directamente, siga el bucle (porque charopcionMenu daría error)
			String entrada = sc.nextLine().trim().toLowerCase();
			if (entrada.isEmpty()) {
				continue;
			}
			opcionMenu = entrada.charAt(0);

			// flujo opciones
			switch (opcionMenu) {
			case 'i':
				System.out.println("¿Quieres buscar al personaje por nombre (n) o índice (i)?: ");
				String opcionBuscar = sc.nextLine().trim().toLowerCase();

				if (opcionBuscar.startsWith("n")) {
					System.out.println("Introuce el nombre: ");
					String nombreBuscado = sc.nextLine().trim();
					boolean nombreEncontrado = false;

					for (byte i = 0; i < nombreConcursantes.length; i++) {
						if (nombreConcursantes[i] != null && nombreConcursantes[i].equalsIgnoreCase(nombreBuscado)) {
							nombreEncontrado = true;
							System.out.println(Funciones.imprimePersonaje(nombreConcursantes, profeMeTieneMania,
									alturaConcursantes, añoNacimientoConcursantes, habilidadConcursantes, i));
						}
					}
					if (nombreEncontrado == false) {
						System.out.println("No se ha encontrado al personaje");
					}
				} else if (opcionBuscar.startsWith("i")) {
					byte indice = -1;

					while (indice < 0 || indice >= nombreConcursantes.length) {
						System.out.println("Introduce el índice entre 0 y " + (nombreConcursantes.length - 1) + ":");
						try {
							indice = Byte.parseByte(sc.nextLine().trim());

							if (indice < 0 || indice >= nombreConcursantes.length) {
								System.err.println("Introduce un índice válido");
							}
						} catch (NumberFormatException e) {
							System.err.println("Introduce un índice válido");
						}
					}
					System.out.println(Funciones.imprimePersonaje(nombreConcursantes, profeMeTieneMania,
							alturaConcursantes, añoNacimientoConcursantes, habilidadConcursantes, indice));
				}
			case 't':
				System.out.println(Funciones.imprimeTodosLosPersonajes(nombreConcursantes, profeMeTieneMania,
						alturaConcursantes, añoNacimientoConcursantes, habilidadConcursantes));
			} // TERMINAR OPCIONES
		}
		System.out.println("Personajes vivos: "+Funciones.cuentaPersonajesVivos(nombreConcursantes));

	}
}
