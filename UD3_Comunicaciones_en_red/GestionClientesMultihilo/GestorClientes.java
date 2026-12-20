package GestionClientesMultihilo;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * GestorClientes: clase encargada de almacenar y gestionar los clientes que
 * utiliza el servidor.
 * 
 * Todos los ManejadorCliente accederán al mismo objeto GestorClientes. Por
 * tanto, el HashMap será un recurso compartido entre varios hilos.
 */

public class GestorClientes {

	private HashMap<Integer, Cliente> clientes;

	public GestorClientes() {
		this.clientes = new HashMap<>();
		clientes.put(1, new Cliente(1, "Ana", "+344534"));
		clientes.put(2, new Cliente(2, "Pepe", "+34634534"));
		clientes.put(3, new Cliente(3, "Juan", "+3446867867"));
	}

	public synchronized Cliente buscarPorId(int id) {
		return clientes.get(id);
	}

	public synchronized ArrayList<Cliente> listarTodos() {
		return new ArrayList<>(clientes.values());
	}

}
