package nombrePersona;
import java.util.Scanner;
public class Persona {
	public static void main(String[] args) {
		var lector = new Scanner(System.in);
		System.out.print("¿Cual es su nombre:");
		var nombre = lector.nextLine();
		System.out.println("Tu nombre es:" + nombre);
	}

}
