package es.studium.Ejercicio7;

/**
 * Clase principal de prueba para la gestión de coches y pilotos de una carrera.
 * Instancia varios coches y pilotos asociados para mostrar su presentación por consola.
 * 
 * @author Laura
 * @version 1.0
 */
public class TestCarrera {

	/**
	 * Método principal que ejecuta la aplicación.
	 * Crea dos coches, dos pilotos asociados a ellos e imprime por pantalla
	 * un mensaje de saludo con el nombre de cada piloto.
	 * 
	 * @param args Argumentos de la línea de comandos (no utilizados en este programa).
	 */
	public static void main(String[] args) {
		Coche coche1 = new Coche("Ferrari", "SF-24", 2024, true);
		Coche coche2 = new Coche("Mercedes", "W15", 2024, true);

		Piloto piloto1 = new Piloto("Carlos Sainz", "Española", coche1);
		Piloto piloto2 = new Piloto("Lewis Hamilton", "Britanica", coche2);

		System.out.println("Hola, me llamo " + piloto1.getNombre());
		System.out.println("Hola, me llamo " + piloto2.getNombre());
	}
	/**
	 * Constructor por defecto de la clase {@code TestCarrera}.
	 */
	public TestCarrera() {
	}

}