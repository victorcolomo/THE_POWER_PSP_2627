package ejemplo2_Socket_UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Emisor {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		try {
			
			DatagramSocket ds = new DatagramSocket();
			// Direccion del servidor
			InetAddress destino = InetAddress.getByName("localhost");
			
			System.out.print("Mensaje a enviar: ");
			String mensaje = scan.nextLine();
			
			// Construir mensaje para enviar al servidor
			DatagramPacket peticion = new DatagramPacket(
					mensaje.getBytes(), 
					mensaje.length(), 
					destino, 
					2500);
			
			ds.send(peticion);
			System.out.println("[INFO] Paquete enviado al servidor");
			
			
			// Leer mensaje de respuesta del servidor
			byte mensajeRecibido[] = new byte[100];
			DatagramPacket recibido = new DatagramPacket(mensajeRecibido, 100);
			ds.receive(recibido);
			
			String texto = new String(mensajeRecibido).trim();
			System.out.println(texto);
			
			// Terminada la comunicación, cerrar datagramsocket
			ds.close();
			scan.close();
			
		}catch (Exception e) {
			// TODO: handle exception
		}
		

	}

}
