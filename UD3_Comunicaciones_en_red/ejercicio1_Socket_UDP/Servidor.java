package ejercicio1_Socket_UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Servidor {

	public static String generarFecha() {
		LocalDate fecha = LocalDate.now();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yy");
		return fecha.format(formato);
	}
	
	public static String generarHora() {
		LocalDateTime hora = LocalDateTime.now();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");
		return hora.format(formato);
	}
	
	
	public static void main(String[] args) {
		
		try {
			
			InetSocketAddress direccion = new InetSocketAddress("localhost", 2500);
			DatagramSocket ds = new DatagramSocket(direccion);
			
			while(true) {
				// Recibimos peticion del cliente
				byte mensaje[] = new byte[100];
				DatagramPacket peticion = new DatagramPacket(mensaje, 100);
				ds.receive(peticion);
	
				// Enviar respuesta al cliente			
				// Tipo de peticion 1-2
				String tipoPeticion = new String(mensaje).trim();
				String mensajeRespuesta;
				if(tipoPeticion.equals("1")) {
					mensajeRespuesta = generarHora();
				}else if(tipoPeticion.equals("2")) {
					mensajeRespuesta = generarFecha();
				}else {
					mensajeRespuesta = "[ERROR] Peticion incorrecto";
				}
				
				DatagramPacket respuesta = new DatagramPacket(
						mensajeRespuesta.getBytes(), 
						mensajeRespuesta.length(), 
						peticion.getAddress(), 
						peticion.getPort());
				
				ds.send(respuesta);
			}
		}catch (Exception e) {
			// TODO: handle exception
		}

	}
}
