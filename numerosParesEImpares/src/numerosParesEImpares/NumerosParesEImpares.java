package numerosParesEImpares;
import java.util.Scanner;
import modelo.ParesEImparesDosArreglos;
public class NumerosParesEImpares {
	private static Scanner lector;
	public static void main(String[] args) {
		int cantidadNumeros=0;
		lector = new Scanner (System.in);
		ParesEImparesDosArreglos obj = new ParesEImparesDosArreglos();
		System.out.print("¿cuantos numeros desea agregar a este programa? ");
		cantidadNumeros = lector.nextInt();
		obj.arreglos(cantidadNumeros);
		obj.comparacionParesEImparesArreglos();
	}
}