package tema3_CONCURRENCIA_ejercicio3_2;

public class Reloj {

	
	public static void main (String[]args) {
		Runnable escribeHora = new Hora();
		Thread hora = new Thread(escribeHora);
		
		Runnable escribeHola = new Hola();
		Thread hola = new Thread(escribeHola);
		
		Runnable reproduceSonido = new Sonido();
		Thread sonido = new Thread(reproduceSonido);
		
		hora.start();
		sonido.start();
		hola.start();
		
	}
}
