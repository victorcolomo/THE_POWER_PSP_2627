package ejemplo2_Socket_UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketException;

public class Receptor {

	public static void main(String[] args) {

		try {
			// Objeto para la dirección y el puerto del servidor
			InetSocketAddress direccion = new InetSocketAddress("localhost", 2500);
			DatagramSocket ds = new DatagramSocket(direccion);
			System.out.println("[INFO] Servidor listo para recibir datos");

			while (true) {
				// Bytes donde guardamos el contenido del datagrama
				byte mensaje[] = new byte[100];

				// Definimos DatragramPacket donde se guardar el datagrama enviado por el
				// cliente
				DatagramPacket carta = new DatagramPacket(mensaje, 100);

				// Recibir peticion del cliente
				ds.receive(carta);

				// Convertiomos a texto el mensaje del cliente
				String texto = new String(mensaje).trim();

				System.out.println("[INFO] Mensaje recibido del cliente: " + texto);

				// Enviar mensaje al cliente
				String textoRespuesta = "Size: " + texto.length();
				// Construimos el datagrama que vamos a enviar al cliente
				// Contenido mensaje | tamaño | IP destino | Puerto destino
				InetAddress direccionDestino = carta.getAddress();
				int puertoDestino = carta.getPort();

				DatagramPacket respuesta = new DatagramPacket(textoRespuesta.getBytes(), textoRespuesta.length(),
						direccionDestino, puertoDestino);

				ds.send(respuesta);
			}
			// Terminada la comunicación, cerrar datagramsocket
			// ds.close();

		} catch (SocketException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
