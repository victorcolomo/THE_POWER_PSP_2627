package GestionClientesMultihilo;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * ClienteConsola: aplicación que permite al usuario comunicarse con el servidor
 * TCP desde una consola.
 * 
 * Envía peticiones de texto y recibe respuestas mediante objetos Java.
 */
public class ClienteConsola {

	public static void main(String[] args) {

		try (Socket socket = new Socket("localhost", 5000)) {

			
			// Obtienemos el flujo de salida del socket. 
			// Permite enviar información desde el cliente hacia el servidor.
			PrintWriter salidaTexto = new PrintWriter(
					new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);

			// Obtienemos el flujo de entrada del socket. Permite recibir
			// información enviada por el servidor.
			ObjectInputStream entradaObjetos = new ObjectInputStream(socket.getInputStream());
			
			Scanner teclado = new Scanner(System.in);
			
			System.out.println("[INFO] Conectado al servidor");
			String peticion = "";

			// 	BUCLE PRINCIPAL: permite realizar varias operaciones utilizando
			// la misma conexión TCP.
			while (true) {
				
				// Mostramos el menú de opciones.
				System.out.println("1. Buscar cliente por ID");
				System.out.println("2. Listar todos los clientes");
				System.out.println("3. Salir");
				System.out.print("Dime una opcion: ");
				String opcion = teclado.nextLine();

				// Compruebamos qué opción ha seleccionado el usuario
				// se construye la petición correspondiente.
				switch (opcion) {
				case "1": 
					System.out.println("Dime el id: ");
					String id = teclado.nextLine();
					peticion = "BUSCAR|" + id;
					break;
				case "2":
					peticion = "LISTAR";
					break;
				case "3":
					peticion = "SALIR";
					break;
				default:
					System.out.println("[ERROR] Opcion incorrecta");
					continue;
				}

				// Enviamos peticion al servidor

				salidaTexto.println(peticion);
				// readObject(): espera hasta recibir un objeto
				// operación bloqueante, el programa se queda a la espera
				// hasta que llegar la respues o se produce un error
				Object respuesta = entradaObjetos.readObject();
				
				// Tratamiento de la respuesta
				if (opcion.equalsIgnoreCase("1")) {
					if (respuesta instanceof Cliente) {
						Cliente cliente = (Cliente) respuesta;
						System.out.println(cliente);
					} else if (respuesta == null) {
						System.out.println("Cliente no encontrada");
					}
				} else if (opcion.equalsIgnoreCase("2")) {

					if (respuesta instanceof ArrayList<?>) {
						ArrayList<?> lista = (ArrayList<?>) respuesta;
						for (Object elemento : lista) {
							Cliente c = (Cliente) elemento;
							System.out.println(c);
						}
					}

				} else if (opcion.equalsIgnoreCase("3")) {
					break;
				}

			}
			teclado.close();
		} catch (IOException | ClassNotFoundException e) {
			System.out.println("Error en la comunicación");
			e.printStackTrace();
		} 

	}

}
