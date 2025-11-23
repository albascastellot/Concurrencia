package tema3_CONCURRENCIA_ej3_8_PARKING;

public class SensorSalida extends Thread{
	private String id;
	private Parking parking;
	
	public SensorSalida (String id, Parking parking) {
		this.id = id;
		this.parking=parking;
	}
	
	public void run() {
		while(true) {
			if(detectaVehiculo(id))
				parking.sale(id);
		}
	}
	
	public boolean detectaVehiculo(String id) {
		//...
	}
}
