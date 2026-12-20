package Ejercicio2_Socket;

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
			InetSocketAddress direccion = new InetSocketAddress("localhost", 3000);

			// 3º Conectamos el socket al servidor
			cliente.connect(direccion);
			System.out.println("[INFO] Conectado la servidor: " + direccion.getAddress() + ":" + direccion.getPort());

			// 4º Obtenemos los stream de entrada y salida
			InputStream entrada = cliente.getInputStream();
			OutputStream salida = cliente.getOutputStream();
			String respuesta = "";
			
			while(!respuesta.equalsIgnoreCase("GANA") && !respuesta.equalsIgnoreCase("PIERDE")) {
				// Pedimos numero al cliente
				System.out.print("Adivina el número(1-20): ");
				int numero = scan.nextInt();
				
				// Enviamos el mensaje al servidor
				salida.write(String.valueOf(numero).getBytes());
				
				// Recibimos respuesta
				byte mensaje[] = new byte[100];
				entrada.read(mensaje);
				respuesta = new String(mensaje).trim();
				System.out.println(respuesta);
			}
			
			salida.close();
			entrada.close();
			cliente.close();
			scan.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("[ERROR]");
		}

	}

}
