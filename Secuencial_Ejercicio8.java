import java.util.Scanner;

public class Secuencial_Ejercicio8{
	 public static void main(String[]args){
		double numero, resultado;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula el 27% de un número.\n");
		System.out.println("Ingrese un número:\n");
		numero=sc.nextDouble();
		resultado=0.27*numero;
		System.out.println("\nEl 27% de "+numero+" es : "+resultado);
	}
}
