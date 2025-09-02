package matrices2x2;
import matricesFxC.MatricesFilasxColumnas;
public class MatrizCon0s {
	public static void main(String[] args) {
	MatricesFilasxColumnas obj = new MatricesFilasxColumnas();//instancia de la clase "MatricesFilasXColumnas"
	int[][]a = new int [2][2]; //misma N cantidad de filas y columnas para una matriz cuadrada
	int[][]b = new int[3][3];
	for (int i = 0; i < a.length; i++) {//ciclo para recorrer i (fila)
		for (int j = 0; j < a.length; j++) {//ciclo para recorrer j (columna)
			a [i][j]=0; //valores asignados a cada fila y columna
			System.out.print("["+a[i][j]+"]"); //salida y muestreo de la matriz a, digitado los corchetes en el codigo
		}
		System.out.println();//separacion lineal para el recorrido de N filas con N columnas
	}
	for (int i = 0; i < b.length; i++) {
		System.out.println("\n");//salto de linea antes de mostrar la matriz b, digitado los corchetes en el codigo
		for (int j = 0; j < b.length; j++) {
			System.out.print("["+b[i][j]+"]");
		}
	}
	System.out.println("\n");//otro salto de linea antes de pedirle al cliente cantidad de filas y columnas para elaborar una matriz nueva
	obj.matriz(0, 0);//instancia de metodo de la clase "MatricesFilasXColumnas"
	}
}