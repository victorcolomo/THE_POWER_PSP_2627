package Ejemplo1_Socket;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

	public static void main(String[] args) {
		try {
			Scanner scan = new Scanner(System.in);
			// 1º Creamos socket
			Socket cliente = new Socket();
			// 2º Creamos objeto para la direccion y puerto del servidor
			InetSocketAddress direccion = new InetSocketAddress("localhost", 2000);

			// 3º Conectamos el socket al servidor
			cliente.connect(direccion);
			System.out.println("[INFO] Conectado la servidor: " + direccion.getAddress() + ":" + direccion.getPort());

			// 4º Obtenemos los stream de entrada y salida
			InputStream entrada = cliente.getInputStream();
			OutputStream salida = cliente.getOutputStream();
			String texto = "";

			while (!texto.equalsIgnoreCase("FIN")) {
				// 5º Pedimos texto por teclado
				System.out.print("Dime el texto[FIN para termina]: ");
				texto = scan.nextLine();
				// 6º Enviamos el texto al servidor
				salida.write(texto.getBytes());
				// 7º Recibimos el mensaje del servidor
				// Declaramos la variable para guardar el mensaje
				byte mensaje[] = new byte[100];
				entrada.read(mensaje);
				String textoServidor = new String(mensaje).trim();
				System.out.println("Respuesta servidor: " + textoServidor);
			}

			// salida.close();
			// entrada.close();
			// cliente.close();
			// scan.close();
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}
