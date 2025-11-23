package tema3_CONCURRENCIA_ejercicio3_2;

import java.awt.Toolkit;
import java.util.Scanner;

public class Sonido implements Runnable{

	public void run() {
		Scanner sc = new Scanner(System.in);
		/**
		 * la clase Scanner es una clase para manejar comunicacion con diferentes
		 * cosas del ordenador (por ejemplo, con el teclado o para leer un fichero o
		 * para establecer una conexion de red)
		 * cuando creamos un objeto de la clase Scanner poniendo System.in es para que 
		 * el objeto sea capaz de atender al teclado: ese objeto está todo el rato pendiente del teclado
		 * y así va a hacer algo en bucle (lo de dentro del while) va a esperar hasta que se le dé
		 * al intro en el teclado y entonces suena un pitido
		 */
		while(true) {
			sc.nextLine();//espera a que alguien ponga algo en el teclado y le de al intro
			Toolkit.getDefaultToolkit().beep();//genera pitidos
		}
	}
	
	/**
	 * en este caso no hay sleep, lo que hay es una espera ACTIVA, hay alguien pendiente todo el rato
	 * del teclado hasta que se pulsa intro
	 */
	
}
