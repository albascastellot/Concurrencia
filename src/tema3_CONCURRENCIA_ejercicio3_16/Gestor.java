package tema3_CONCURRENCIA_ejercicio3_16;

public class Gestor { //CLASE MONITOR
	
	private int turnoActual = 0;
	private int ultimoTurnoDado = 0;
	
	//devuelve turnos correlativos
	public synchronized int getTurno() {
		ultimoTurnoDado++;
		return ultimoTurnoDado;
	}
	
	//avanza el turno actual al numero siguiente
	public synchronized void avanzaTurno() {
		turnoActual++;
	}
	
	//dice en qué turno estamos
	public int getActual() {
		return turnoActual;
	}

	
}
