package productoMatrices;
import java.util.Scanner;
public class MultiplicacionMatrices {
	public static void main(String[] args) {
		A obj = new A();
		int  F, C;
		try (Scanner lt = new Scanner(System.in)) {
			System.out.println("¿cuantas filas quieres? (las columnas seran de la misma cantidad que las filas): ");
			F = lt.nextInt();
		}
		C=F;
		obj.f(F, C);
		}
	}