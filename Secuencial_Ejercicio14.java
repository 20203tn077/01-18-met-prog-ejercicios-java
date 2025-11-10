import java.util.Scanner;

public class Secuencial_Ejercicio14{
	public static void main(String[]args){
		int numero,cubo;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula el cubo de un número.\n");
		System.out.println("Ingrese un número:\n");
		numero=sc.nextInt();
		cubo=numero*numero*numero;
		System.out.println("\nEl cubo de "+numero+" es: "+cubo);
	}
}
