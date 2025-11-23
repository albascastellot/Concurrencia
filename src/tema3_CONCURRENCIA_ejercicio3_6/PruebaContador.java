package tema3_CONCURRENCIA_ejercicio3_6;

public class PruebaContador {
	public static void main (String[]args) throws InterruptedException {
		Contador contador = new Contador(0); //te creas UN SOLO contador
		Thread hebra1 = new Incrementa(contador);
		Thread hebra2 = new Incrementa(contador);
		
		//pero te has creado DOS HEBRAS con acceso AL MISMO contador
		/**esto va a provocar que no salga el resultado esperado sino que se pisoteen las acciones de las dos hebras
		 * porque claro las dos hebras se van entrelazando:
		 * hebra1 coge y suma 1 al c
		 */
		
		hebra1.start();
		hebra2.start();
		hebra1.join();
		hebra2.join();
		System.out.println(contador.valor()); 
		//ahora sí hemos conseguido exclusión mutua para evitar el problema de las condiciones de carrera
	}

}
