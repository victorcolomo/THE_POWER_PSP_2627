package Ejemplo1_Socket;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public static void main(String[] args) {

		try {
			// 1º Creamos el ServerSocket
			ServerSocket servidor = new ServerSocket();
			// 2º Creamos objeto para la direccion y puerto del servidor
			InetSocketAddress direccion = new InetSocketAddress("localhost", 2000);
			// 3º Vinculamos la direccion al servidor
			servidor.bind(direccion);
			System.out.println("[INFO] Servidor creado");
			System.out.println("[INFO] Direccion IP: " + direccion.getAddress());
			System.out.println("[INFO] Direccion IP: " + direccion.getPort());
			
			while(true) {
				// 4º El servidor se queda a la espera de que se conecten cliente
				Socket socket = servidor.accept();
				System.out.println("[INFO] Cliente conectado");
				// 5º Obtener los flujos de entrada y salida del socket
				InputStream entrada = socket.getInputStream();
				OutputStream salida = socket.getOutputStream();
				String textoEntrada = "";
	
				while (!textoEntrada.equalsIgnoreCase("FIN")) {
					// 6º Servidor recibe cadena
					// Declaramos variable para almacener el mensaje del cliente
					byte mensaje[] = new byte[100];
					// Leemos el mensaje del cliente
					entrada.read(mensaje);
					// Convertimos a texto
					textoEntrada = new String(mensaje).trim();
					System.out.println("[INFO] Mensaje recibido del cliente: " + textoEntrada);
					if (textoEntrada.equalsIgnoreCase("FIN")) {
						salida.write("Conexion finalizada".getBytes());
					} else {
						// 7º Servidor envía respuesta
						// Creamos mensaje de salida
						String textoSalida = "Tu mensaje tiene: " + textoEntrada.length() + " caracteres";
						salida.write(textoSalida.getBytes());
					}
				}
			}
			// 8º Cerrar
			//salida.close();
			//entrada.close();
			//socket.close();
			//servidor.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
