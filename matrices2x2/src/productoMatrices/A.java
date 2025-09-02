package productoMatrices;
public class A {
	public int f(int F, int C) {
		int random, liSup=100, liInf=1;
		int[][]tabla1=new int[F][C];
		int[][]tabla2=new int[F][C];
		System.out.println("1°ra matriz: ");
		for (int i = 0; i < tabla1.length; i++) {
			for (int j = 0; j < tabla1.length; j++) {
				random = (int) (Math.random()*liSup+liInf);
				tabla1[i][j]=random;
				System.out.print("["+tabla1[i][j] +"]");
			}
			System.out.println();
			}
		System.out.println();
		System.out.println("2°da matriz: ");
		for (int i = 0; i < tabla2.length; i++) {
			for (int j = 0; j < tabla2.length; j++) {
				random = (int) (Math.random()*liSup+liInf);
				tabla2[i][j]=random;
				System.out.print("["+tabla2[i][j] +"]");
			}
			System.out.println();
			}
		System.out.println();
		System.out.println("Productos de las matrices: ");
		for (int i = 0; i < tabla2.length; i++) {
			for (int j = 0; j < tabla2.length; j++) {
				System.out.print("["+(tabla1[i][j] + tabla2[i][j])+"]");
			}
			System.out.println();
			}
		return liInf;	
	}
}