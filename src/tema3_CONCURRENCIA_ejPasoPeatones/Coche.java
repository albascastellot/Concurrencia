package tema3_CONCURRENCIA_ejPasoPeatones;

public class Coche extends Thread{

	private int idCoche;
	private PasoPeatones monitor;
	
	public Coche(PasoPeatones monitor, int idCoche) {
		this.idCoche = idCoche;
		this.monitor = monitor;
		this.start();
	}
	
	public void run() {
		try {
			this.monitor.entrarCoche(idCoche);
			Thread.sleep(10000);
			this.monitor.salirCoche(idCoche);
		}catch(InterruptedException e) {}
	}
}
