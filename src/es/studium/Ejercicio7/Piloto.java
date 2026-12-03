package es.studium.Ejercicio7;

/**
 * Representa un piloto con su nombre, su nacionalidad y el coche asignado.
 * 
 * @author Laura
 * @version 1.0
 */
public class Piloto {

	/** Nombre del piloto. */
	String nombre;

	/** Nacionalidad del piloto. */
	String nacionalidad;

	/** Coche asignado al piloto. */
	Coche coche;

	/**
	 * Crea un nuevo piloto con sus datos iniciales y su coche asignado.
	 * 
	 * @param nombre Nombre del piloto.
	 * @param nacionalidad Nacionalidad del piloto.
	 * @param coche Coche asignado al piloto.
	 */
	public Piloto(String nombre, String nacionalidad, Coche coche) {
		super();
		this.nombre = nombre;
		this.nacionalidad = nacionalidad;
		this.coche = coche;
	}

	/**
	 * Obtiene el coche asignado al piloto.
	 * 
	 * @return Coche asignado al piloto.
	 */
	public Coche getCoche() {
		return coche;
	}

	/**
	 * Establece o actualiza el coche asignado al piloto.
	 * 
	 * @param coche Nuevo coche del piloto.
	 */
	public void setCoche(Coche coche) {
		this.coche = coche;
	}

	/**
	 * Obtiene el nombre del piloto.
	 * 
	 * @return Nombre del piloto.
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Establece o actualiza el nombre del piloto.
	 * 
	 * @param nombre Nuevo nombre del piloto.
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * Obtiene la nacionalidad del piloto.
	 * 
	 * @return Nacionalidad del piloto.
	 */
	public String getNacionalidad() {
		return nacionalidad;
	}

	/**
	 * Establece o actualiza la nacionalidad del piloto.
	 * 
	 * @param nacionalidad Nueva nacionalidad del piloto.
	 */
	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

}