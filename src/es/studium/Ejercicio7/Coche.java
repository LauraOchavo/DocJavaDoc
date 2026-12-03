package es.studium.Ejercicio7;

/**
 * Representa un coche con su fabricante, modelo, año de fabricación
 * e indicador de si utiliza gasolina.
 * 
 * @author Laura
 * @version 1.0
 */
public class Coche {

	/** Nombre del fabricante del coche. */
	String fabricante;

	/** Modelo del coche. */
	String modelo;

	/** Año en el que se fabricó el coche. */
	int anoFabricacion;

	/** Indica si el coche es de gasolina ({@code true}) o no ({@code false}). */
	boolean gasolina;

	/**
	 * Crea un nuevo coche con sus datos iniciales.
	 * 
	 * @param fabricante Fabricante del coche.
	 * @param modelo Modelo del coche.
	 * @param anoFabricacion Año de fabricación del coche.
	 * @param gasolina Indica si es de gasolina ({@code true}) o no ({@code false}).
	 */
	public Coche(String fabricante, String modelo, int anoFabricacion, boolean gasolina) {
		super();
		this.fabricante = fabricante;
		this.modelo = modelo;
		this.anoFabricacion = anoFabricacion;
		this.gasolina = gasolina;
	}

	/**
	 * Obtiene el fabricante del coche.
	 * 
	 * @return Fabricante del coche.
	 */
	public String getFabricante() {
		return fabricante;
	}

	/**
	 * Establece o actualiza el fabricante del coche.
	 * 
	 * @param fabricante Nuevo fabricante del coche.
	 */
	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	/**
	 * Obtiene el modelo del coche.
	 * 
	 * @return Modelo del coche.
	 */
	public String getModelo() {
		return modelo;
	}

	/**
	 * Establece o actualiza el modelo del coche.
	 * 
	 * @param modelo Nuevo modelo del coche.
	 */
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	/**
	 * Obtiene el año de fabricación del coche.
	 * 
	 * @return Año de fabricación.
	 */
	public int getAnoFabricacion() {
		return anoFabricacion;
	}

	/**
	 * Establece o actualiza el año de fabricación del coche.
	 * 
	 * @param anoFabricacion Nuevo año de fabricación.
	 */
	public void setAnoFabricacion(int anoFabricacion) {
		this.anoFabricacion = anoFabricacion;
	}

	/**
	 * Indica si el coche es de gasolina.
	 * 
	 * @return {@code true} si es de gasolina; {@code false} en caso contrario.
	 */
	public boolean isGasolina() {
		return gasolina;
	}

	/**
	 * Establece o actualiza si el coche es de gasolina.
	 * 
	 * @param gasolina {@code true} si es de gasolina; {@code false} en caso contrario.
	 */
	public void setGasolina(boolean gasolina) {
		this.gasolina = gasolina;
	}

	/**
	 * Muestra por consola el fabricante, el modelo, el año de fabricación
	 * y si el coche es de gasolina.
	 */
	public void MostrarDatos() {
		System.out.println("Fabricante: " + fabricante);
		System.out.println("Modelo: " + modelo);
		System.out.println("Año de fabricación: " + anoFabricacion);
		System.out.println("Es gasolina: " + gasolina);
	}

}
