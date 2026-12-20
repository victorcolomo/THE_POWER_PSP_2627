package GestionClientesMultihilo;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * ManejadorCliente representa la tarea encargada de atender la comunicación con
 * un cliente concreto.
 * 
 * Cada vez que se conecta un cliente al servidor, se crea un objeto
 * ManejadorCliente para gestionar esa conexión.
 */
public class ManejadorCliente implements Runnable {

	// Socket correspondiente a la conexión de este cliente
	private Socket socket;
	// Referencia al gestor de clientes compartido
	private GestorClientes gestor;

	public ManejadorCliente(Socket socket, GestorClientes gestos) {
		this.socket = socket;
		this.gestor = gestos;
	}

	// Es el método que se ejecutará cuando el ExecutorService
	// asigne esta tarea a uno de sus hilos.
	@Override
	public void run() {

		try (Socket cliente = socket) {

			// Establecemos un tiempo máximo de espera
			// de 60.000 milisegundos (60 segundos) para las operaciones
			// de lectura del socket.
			cliente.setSoTimeout(60000);
			// Obtienemos el flujo de salida del socket para enviar
			// información desde el servidor hacia el cliente.
			ObjectOutputStream salidaObjetos = new ObjectOutputStream(cliente.getOutputStream());
			// flush() fuerza el envío de los datos que puedan estar lmacenados en el búfer
			// del flujo.
			salidaObjetos.flush();
			// Obtiene el flujo de entrada del socket para recibir
			// información enviada por el cliente.
			BufferedReader entrada = new BufferedReader(
					new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));

			String peticion;

			while ((peticion = entrada.readLine()) != null) {

				if (peticion.equalsIgnoreCase("SALIR")) {
					salidaObjetos.writeObject("OK|ADIOS");
					// Forzamos el envío de la respuesta pendiente
					salidaObjetos.flush();
					break;
				}

				// Si la petición no es SALIR, llamamos al método
				// que se encarga de analizarla y generar la respuesta.
				procesarPeticion(peticion, salidaObjetos);

			}
			// Cerramos los flujos
			salidaObjetos.close();
			entrada.close();

		} catch (SocketTimeoutException e) {
			// Esta excepción se produce cuando una lectura del socket
			// supera el tiempo de espera configurado con setSoTimeout().
			System.out.println("Cliente desconectado por tiempo de espera");
		} catch (Exception e) {
			System.out.println("Error al anteder un cliente");
			e.printStackTrace();
		}

	}

	// Recibe una petición de texto y decide qué operación debe realizar.
	private void procesarPeticion(String peticion, ObjectOutputStream salidaObjetos) {

		try {
			// Dividimos la cadena
			String partes[] = peticion.split("\\|");

			// COMPROBAMOS SI LA OPERACIÓN ES BUSCAR
			if (partes[0].equalsIgnoreCase("BUSCAR")) {
				// Una petición BUSCAR debe tener exactamente dos partes
				if (partes.length != 2) {
					salidaObjetos.writeObject("ERROR|FORMATO INCORRECTO");
					// Forzamos el envío de la respuesta pendiente
					salidaObjetos.flush();
					return;
				}
				// Obtenemos el id
				int id = Integer.parseInt(partes[1]);
				// Buscamos el cliente
				Cliente cliente = gestor.buscarPorId(id);
				// reset() limpia el estado interno que utiliza
				// ObjectOutputStream para recordar los objetos
				// que ya ha enviado.Java puede reutilizar referencias a objetos enviados
				// anteriormente en lugar de volver a serializarlos
				salidaObjetos.reset();
				// Enviamos el objeto Cliente
				salidaObjetos.writeObject(cliente);
				// Forzamos el envío de la respuesta pendiente
				salidaObjetos.flush();
				// COMPROBAMOS SI LA OPERACIÓN ES LISTAR
			} else if (partes[0].equalsIgnoreCase("LISTAR")) {
				// Si la petición contiene más partes, no es válida.
				if (partes.length != 1) {
					salidaObjetos.writeObject("ERROR|FORMATO INCORRECTO");
					// Forzamos el envío de la respuesta pendiente
					salidaObjetos.flush();
					return;
				}
				// Obtenemos todos los clientes
				ArrayList<Cliente> clientes = gestor.listarTodos();
				salidaObjetos.reset();
				salidaObjetos.writeObject(clientes);
				// Forzamos el envío de la respuesta pendiente
				salidaObjetos.flush();
				return;
			} else {
				salidaObjetos.writeObject("ERROR|PETICION NO VALIDA");
				// Forzamos el envío de la respuesta pendiente
				salidaObjetos.flush();
			}
		} catch (Exception e) {
			System.out.println("Error al anteder un cliente");
			e.printStackTrace();
		}
	}
}
