package tema3_CONCURRENCIA_ejPasoPeatones;

public class Peaton extends Thread{

	private int idPeaton;
	private PasoPeatones monitor;
	public Peaton (int idPeaton, PasoPeatones monitor) {
		this.idPeaton = idPeaton;
		this.monitor = monitor;
		this.start();
	}
	
	public void run() {
		try {
			this.monitor.entrarPeaton(idPeaton);
			Thread.sleep(10000);
			this.monitor.salirPeaton(idPeaton);
		}catch(InterruptedException e) {}
	}
	
	
}
