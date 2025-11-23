package tema3_CONCURRENCIA_ejercicio3_1;

import java.util.*;

public class Hora extends Thread{

	public void run() {//codigo concurrente
		try {
			while(true) {
				sleep(1000); //esperar 1 segundo
				System.out.println(new Date());
			}
		}catch(InterruptedException e) {
			return; //termina esta hebra
		}
	}
	
}
