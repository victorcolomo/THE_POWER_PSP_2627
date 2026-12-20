package Ejercicio2_Socket;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public static void main(String[] args) {

		try {
			// 1º Crear ServerSocket
			ServerSocket servidor = new ServerSocket();
			// 2º Creamos objeto para la direccion y puerto del servidor
			InetSocketAddress direccion = new InetSocketAddress("localhost", 3000);
			// 3º Vinculamos la direccion al servidor
			servidor.bind(direccion);

			System.out.println("[INFO] Servidor creado");
			System.out.println("[INFO] Direccion IP: " + direccion.getAddress());
			System.out.println("[INFO] Direccion IP: " + direccion.getPort());
			
			while(true) {
				// Aceptar conexiones de los cliente
				Socket socket = servidor.accept();
				
				// Obtenemos los stream de entrada y salida
				InputStream entrada = socket.getInputStream();
				OutputStream salida = socket.getOutputStream();
				
				// Por cada cliente creamos un objeto de tipo Juego
				Juego juego = new Juego();
				String respuesta = "";
				
				while(!respuesta.equalsIgnoreCase("GANA") && ! respuesta.equalsIgnoreCase("PIERDE") )
				{
					// Recibimos el número del cliente
					byte mensaje[] = new byte[100];
					entrada.read(mensaje);
					String textoEntrada = new String(mensaje).trim();
					int numero = Integer.parseInt(textoEntrada);
					
					System.out.println("[INFO] Numero recibido: "+numero);
					
					// Generamos respuesta y la enviamos
					respuesta = juego.adivinar(numero);
					salida.write(respuesta.getBytes());
					
					System.out.println("[INFO] Respuesta enviada: "+respuesta);
				}
			}
			//salida.close();
			//entrada.close();
			//socket.close();
			//servidor.close();
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("[ERROR] Fallo en el servidor");
		}
	}

}
