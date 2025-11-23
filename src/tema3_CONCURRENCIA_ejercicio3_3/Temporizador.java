package tema3_CONCURRENCIA_ejercicio3_3;

public class Temporizador {

	public static void main (String[] args) {
		int tiempoEspera = 20;
		Thread segundero = new Segundero();
		segundero.start();
		
		try {
			Thread.sleep(tiempoEspera * 1000); //el main es el que espera 20*1000 = 20000ms = 20s
			segundero.interrupt(); //cuando termine el tiempo de espera del main va a lanzarle una excepcion a la hebra provocandola que termine (interrumpirla) terminar su metodo run
		}catch(Exception e) {}
		
	}
}
