package tema3_CONCURRENCIA_ej3_8_PARKING;

public class Supervisor extends Thread{
	
	private Parking parking;
	public Supervisor(Parking parking) {
		this.parking = parking;
	}
	
	public void run() {
		while(true) {
			System.out.println("Numero de plazas ocupadas: " + parking.ocupacion());
			
			try {
				sleep(10000);
			} catch (InterruptedException e) {}
			
		}
	}

}
