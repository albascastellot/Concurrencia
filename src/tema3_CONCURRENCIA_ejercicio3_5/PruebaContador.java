package tema3_CONCURRENCIA_ejercicio3_5;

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
		Thread.sleep(1000); //el metodo main espera un tiempo que le hemos puesto de 5segunods porque pensamos que en ese tiempo las dos hebras ya habrán terminado su ejecucion seguro
		System.out.println(contador.valor()); //creemos que debería salir como resultado 20000
		/**
		 * PERO al ejecutar nos llevamos una sorpresa porque NO sale 20000, de hecho sale un numero
		 * distinto aleatoriamente cada vez que se ejecuta el método
		 * esto es porque como las dos hebras están accediendo al mismo objeto a la vez y esos incrementos que 
		 * hacen que en total deberían dar 20000 se están solapando y algunos "se pierden" haciendo que la cantidad
		 * nunca llegue a 20000.
		 * no hay nadie (ningun "árbitro") que controle eso
		 * la concurrencia se está produciendo mal
		 */
	}

}
