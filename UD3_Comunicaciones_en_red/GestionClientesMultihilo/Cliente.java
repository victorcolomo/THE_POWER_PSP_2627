package GestionClientesMultihilo;

import java.io.Serializable;

/**
 * Clase Cliente: representa a un cliente de nuestra aplicación.
 * 
 * Implementa Serializable para permitir que sus objetos puedan convertirse
 * en una secuencia de bytes y enviarse por la red.
 */
public class Cliente implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private int id;
	private String nombre;
	private String telefono;

	public Cliente(int id, String nombre, String telefono) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.telefono = telefono;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "ID: " + id + " | Nombre: " + nombre + " | Teléfono: " + telefono;
	}

}
