package tema3_CONCURRENCIA_ejPasoPeatones;

public class PasoPeatones { //MONITOR
	
	private int cochesPasando;
	private int peatonesPasando;
	private int peatonesEsperando;
	
	public synchronized void entrarCoche(int idCoche) {
		while(peatonesPasando>0 || peatonesEsperando>0) {
			try {
				wait();
			}catch(InterruptedException e) {}
		}
		cochesPasando++;
	}

	public synchronized void salirCoche(int idCoche) {
		cochesPasando--;
//		if(cochesPasando == 0)
			notifyAll();
	}
	
	public synchronized void entrarPeaton(int idPeaton) {
		peatonesEsperando++;
		while(cochesPasando>0) {
			try {
				wait();
			}catch(InterruptedException e) {}
		}
		peatonesEsperando--;
		peatonesPasando++;
	}
	
	public synchronized void salirPeaton(int idPeaton) {
		peatonesPasando--;
//		if(peatonesPasando == 0)
			notifyAll();
	}
}
