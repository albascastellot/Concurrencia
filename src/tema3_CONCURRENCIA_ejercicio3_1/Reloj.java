package tema3_CONCURRENCIA_ejercicio3_1;

public class Reloj {

	/**
	 * para que organizar y que se ejecuten todas esas hebras, tiene que haber
	 * una clase ejecutable con su main
	 */
	
	public static void main (String[]args) {
		Thread hora = new Hora();
		Thread sonido = new Sonido();
		Thread hola = new Hola();
		//cuando creas un objeto de una clase que hereda de otra, queda mejor (es mas educado) hacerlo con upCastign: ClasePadre nombreobjeto = new ClaseHija();
		hora.start();
		sonido.start();
		hola.start();
		/**
		 * el metodo start es un metodo de la clase thread que no lo hemos declarado en ninguna de las hebras nuestras pero lo tienen heredado de su clase padre y lo pueden usar
		 * invoco al start de una hebra desde el main de la clase ejecutable y ese metodo start es el que llama al metodo run para que ejecute lo que tiene dentro
		 * nosotros nunca vamos a llamar directamente a run como tal, sino que llamamos a start para que prepare al ordenador y llame a run
		 */
	}
}
