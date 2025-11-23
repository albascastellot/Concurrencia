package tema3_CONCURRENCIA_ejercicio3_6;

public class Contador {
	//esta clase no es una hebra es como un ente que sirve para guardar datos y las hebras que creemos acceden a él
	//un objeto de esta clase va a representar un dato al que van a acceder las hebras para hacer cosas con él (incrementarlo)
	private long cuenta;
	public Contador(long valorInicial) {
		cuenta = valorInicial;
	}
	
	public synchronized void incrementar() {
		cuenta++;
	}
	
	public synchronized long valor() {
		return cuenta;
	}

}
