package tema3_CONCURRENCIA_ej3_8_PARKING;

public class Parking {
	private final int capacidad;
	private int n=0;
	
	public Parking(int capacidad) {
		this.capacidad = capacidad;
	}
	
	public synchronized int ocupacion() {
		return n;
	}
	
	public synchronized void entra(String id) {
		while(n>=capacidad)
			try {
				wait();
			} catch (InterruptedException e) {}
		n++;
		abreBarrera(id);
	}
	
	public synchronized void sale(String id) {
		n--;
		abreBarrera(id);
		notifyAll();
		/**
		 * el orden de estas tres sentencias DA IGUAL porque como es un synchronized
		 * sabemos que hasta que no se termine la ejecucion completa de este metodo, ninguna
		 * hebra va a poder intentar entrar ni hacer nada, el momento de notificarlas la
		 * esperanza de que alguna va a poder entrar es siempre despues de la ejecucion completa
		 * de estas tres sentencias
		 * asi que por eso da igual si primero decrementas n y despues abres barrera y despues notificas 
		 * o cualquier otro orden que quieras poner da igual
		 */
	}
	
	public void abreBarrera(String id) {
		
	}
	
	

}
