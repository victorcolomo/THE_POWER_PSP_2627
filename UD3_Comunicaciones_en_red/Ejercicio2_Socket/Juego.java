package Ejercicio2_Socket;

import java.util.Random;

/**
 * tienecomoatributoselnúmeroaleatorioquegenerade1a20yelnúmerodeintentos.
 * TieneelmétodoadivinarStringadivinar(intintento),
 * querecibeelnúmerodelclienteydevuelveeltexto“GANA”,“PIERDE”,“MAYOR”o“MENOR”
 */
public class Juego {

	private int numeroAleatorio;
	private int numeroIntentos;
	
	public Juego() {
		this.numeroIntentos = 0;
		Random rnd = new Random();
		this.numeroAleatorio = rnd.nextInt(1, 21);
		System.out.println("[INFO] Aleatorio: "+numeroAleatorio);
	}
	
	public String adivinar(int intento) {
		
		// Incrementamos el nº de intentos
		this.numeroIntentos++;
		
		if(intento == numeroAleatorio) {
			return "GANA";
		} else if(this.numeroIntentos == 3) {
			return "PIERDE";
		}else if(intento < this.numeroAleatorio) {
			return "MAYOR";
		}else {
			return "MENOR";
		}
	}
	
	
	
	
}
