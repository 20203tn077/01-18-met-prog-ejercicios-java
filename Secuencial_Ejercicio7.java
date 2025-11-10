import java.util.Scanner;

public class Secuencial_Ejercicio7{
	public static void main(String[]args){
		int numero, cuadrado;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula el cuadrado de un número.\n");
		System.out.println("ingrese un número:\n");
		numero=sc.nextInt();
		cuadrado=numero*numero;
		System.out.println("\nEl cuadrado de "+numero+" es: "+cuadrado);
	}
}
