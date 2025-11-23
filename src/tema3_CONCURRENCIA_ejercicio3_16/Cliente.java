package tema3_CONCURRENCIA_ejercicio3_16;

import java.awt.Toolkit;

public class Cliente extends Thread {

	private Gestor gestor;
	
	public Cliente(Gestor gestor) {
		this.gestor = gestor;
	}
	
	public void run(){
		int miTurno = gestor.getTurno();
		int turnoActual;
		do {
			turnoActual = gestor.getActual();
			if(turnoActual==miTurno) {
				Toolkit.getDefaultToolkit().beep(); //BIP()
				Toolkit.getDefaultToolkit().beep(); //BIP()
				return;
			}
			if(miTurno-turnoActual < 5)
				Toolkit.getDefaultToolkit().beep();
			try {
				sleep(10000);
			}catch(InterruptedException e) {}
		} while(miTurno>= turnoActual);
}
	
	
	
	
	
}
