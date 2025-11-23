package tema3_CONCURRENCIA_ejercicio3_2;

import java.util.*;

public class Hora implements Runnable{

	public void run() {//codigo concurrente
		try {
			while(true) {
				Thread.sleep(1000); //esperar 1 segundo
				System.out.println(new Date());
			}
		}catch(InterruptedException e) {
			return; //termina esta hebra
		}
	}
	
}
