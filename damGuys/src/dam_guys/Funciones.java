package dam_guys;
/**
 * 
 */

public class Funciones {
	public static String concatenaArray(String[] array) {
		String ret = "{";
		for (byte i = 0; i < array.length - 1; i++) {
			ret = ret + array[i] + "\t";
		}
		return ret + array[array.length - 1] + "}";
	}

	public static String concatenaArray(byte[] array) {
		String ret = "{";
		for (byte i = 0; i < array.length - 1; i++) {
			ret = ret + array[i] + "\t";
		}
		return ret + array[array.length - 1] + "}";
	}

	public static String concatenaArray(float[] array) {
		String ret = "{";
		for (byte i = 0; i < array.length - 1; i++) {
			ret = ret + array[i] + "\t";
		}
		return ret + array[array.length - 1] + "}";
	}

	public static String concatenaArray(int[] array) {
		String ret = "{";
		for (byte i = 0; i < array.length - 1; i++) {
			ret = ret + array[i] + "\t";
		}
		return ret + array[array.length - 1] + "}";
	}

	public static String imprimePersonaje(String[] nombreConcursantes, boolean[] profeMeTieneMania,
			float[] alturaConcursantes, short[] añoNacimientoConcursantes, char[] habilidadConcursantes, byte i) {

		String mania = "";
		if (profeMeTieneMania[i] == true) {
			mania = "El profe le tiene manía. ";
		} else {
			mania = "El profe no le tiene manía. ";
		}

		String habilidad = "";

		switch (habilidadConcursantes[i]) {
		case 'l':
			habilidad = "listo";
			break;

		case 'r':
			habilidad = "rápido";
			break;

		case 'f':
			habilidad = "friki";
			break;

		case 'd':
			habilidad = "divertido";
			break;

		case 't':
			habilidad = "torpe";
			break;
		}

		return nombreConcursantes[i] + " (" + añoNacimientoConcursantes[i] + "). " + mania + "Altura: "
				+ alturaConcursantes[i] + ", habilidad: " + habilidad;
	}

	public static byte cuentaPersonajesVivos(String[] nombreConcursantes) {
		return 0;
	}

	public static String imprimeTodosLosPersonajes(String[] nombreConcursantes, boolean[] profeMeTieneMania,
			float[] alturaConcursantes, short[] añoNacimientoConcursantes, char[] habilidadConcursantes) {
		String todos="";
		for (byte i = 0; i < nombreConcursantes.length; i++) { // nombreConcursantes.length == nConcursantes (del main)
			todos = todos+Funciones.imprimePersonaje(nombreConcursantes, profeMeTieneMania, alturaConcursantes,
					añoNacimientoConcursantes, habilidadConcursantes, i) + "\n";

		}
		return todos;
	}
}
