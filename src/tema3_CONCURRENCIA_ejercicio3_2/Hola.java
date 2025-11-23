package tema3_CONCURRENCIA_ejercicio3_2;

public class Hola implements Runnable{

	public void run() {
		try {
			while(true) { //se ejecuta eternamente porque nunca se va a dejar de cumlpir la condicion (esta siempre a true)
				Thread.sleep(5000); //esa hebra se detenga completamente y no moleste durante 5000 ms (5segundos)
				System.out.println("Hola");	//pasados los 5" saca por pantalla un hola	
			}
		}catch(InterruptedException e){
			return;
		}	
	}
	//el try-catch es porque el sleep permite lanzar excepciones
	
	//en este tema de concurrencia, las excepciones ya no van a ser solo para dar por saco sino que van a servir para que las hebras se comunciqeun entre ellas
	
	//el metodo run es como un main, que lo que haya dentro se ejecuta
}
