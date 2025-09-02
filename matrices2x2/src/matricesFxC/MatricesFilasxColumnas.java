package matricesFxC;
import java.util.Scanner;
public class MatricesFilasxColumnas {
	public int[][] matriz(int F, int C) {//metodo que recibe filas y columnas, pero retorna la matriz "m"
		try (Scanner lt = new Scanner(System.in)) {
			System.out.println("¿cuantas filas quieres? (las columnas seran de la misma cantidad que las filas): ");
			F = lt.nextInt();
		}
		C=F;//se guarda la cantidad de filas en la variable "columnas" y quedan con la misma cantidad cada uno
		int [][] m = new int[F][C];//matriz para guardar filas y columnas
		for (int i = 0; i < m.length; i++) {//ciclo para recorrer la primera iteracion
			for (int j = 0; j < m.length; j++) {//segunda iteracion
				var ubicacion = j%2==0? "["+(m[i][j]=0)+"]":"["+(m[i][j]=1)+"]";
				System.out.print(ubicacion);
				/*if (j%2==0) {
					System.out.print("["+(m[i][j]=0)+"]");
				}
				else {
					System.out.print("["+(m[i][j]=1)+"]");
				}*/
			}
			System.out.println();
		}
		return m;	
	}
}