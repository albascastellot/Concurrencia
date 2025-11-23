package tema3_CONCURRENCIA_ejercicio3_3;

public class Segundero extends Thread{

	public void run(){
		int segundos = 0;
		try {
			while(true) {
				sleep(1000);
				segundos++;
				System.out.println("Segundos " + segundos);
			}
		}catch(InterruptedException e) {
			System.err.println("Hebra interrumpida."); //el hecho de poner .err. es para que las letras salgan en rojo
			return;
		}
	}
	/**
	 * ahora ya vamos a empezar a entender las excepciones como INTERRUPCIONES:
	 * es una manera de que un subproceso llames a otro y le digas que pare
	 */
	
}
