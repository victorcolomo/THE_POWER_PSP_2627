package GestionClientesMultihilo;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ServidorMulticliente: clase principal de nuestra aplicación
 */
public class ServidorMulticliente {

	public static void main(String[] args) {
		// Creamos el gestoClientes. Contiene el HashMap con los clientes
		// que podrán consultar todos los usuarios conectados.
		GestorClientes gestor = new GestorClientes();
		// Executors es una clase que proporciona métodos para
		// crear diferentes tipos de grupos de hilos.
		// newFixedThreadPool(10): Crea un grupo de trabajo con un máximo de 10 hilos
		// activos.
		ExecutorService pool = Executors.newFixedThreadPool(10);
		// Creamos un servidor TCP que escucha en el puerto 5000.
		try (ServerSocket servidor = new ServerSocket(5000)) {
			System.out.println("[INFO] Servidor escuchando en el puerto 5000...");
			// Bucle principal del servidor
			// Utilizamos while(true) para que el servidor permanezca
			// escuchando continuamente nuevas conexiones.
			while (true) {
				// accept() espera hasta que un cliente solicita
				// establecer una conexión TCP con el servidor
				Socket socket = servidor.accept();
				System.out.println("[INFO] Nuevo cliente conectado");
				// Creamos un nuevo objeto ManejadorCliente.
				// Le pasamos:
				// - socket: la conexión del cliente que acabamos de aceptar.
				// - gestor: la instancia compartida con los datos de clientes.
				// execute():Envía la tarea al ExecutorService para que la ejecute
				// utilizando uno de los hilos disponibles.
				pool.execute(new ManejadorCliente(socket, gestor));
			}
		} catch (Exception e) {
			System.out.println("[ERROR] En servidor: " + e.getMessage());
		} finally {
			// shutdown() inicia un cierre ordenado del grupo de hilos
			pool.shutdown();
		}

	}
}
