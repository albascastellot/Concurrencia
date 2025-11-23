package tema3_CONCURRENCIA_ejercicio3_5;

public class Incrementa extends Thread{ //los objetos de la clase Incrementa van a ser hebras
	Contador contador; //para que la hebra pueda acceder al objeto de la clase contador se le ha puesto como atributo un objeto de esa clase
	public Incrementa (Contador c) {
		contador = c; //cuando tu te creas una hebra le dices a qué objeto contador tienen acceso
	}
	
	//una hebra de estas se va a encargar de coger el objeto contador e incrementarlo durante 10000 veces
	public void run() {
		for(int i=0; i<10000; i++) //durante 10000 veces cada hebra va a hacer lo de dentro del for
			contador.incrementar();
	}

}
