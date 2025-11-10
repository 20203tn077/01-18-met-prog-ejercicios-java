import java.util.Scanner;

public class Secuencial_Ejercicio6{
	public static void main(String[]args){
		double dineroInvertido, ganancia;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula la ganancia generada por el dinero invertido en un banco tras 1 año, se considera una ganancia de 2% mensual.\n");
		System.out.println("Ingrese el dinero invertido:\n");
		dineroInvertido=sc.nextDouble();
		ganancia=dineroInvertido*0.24;
		System.out.println("\nLa ganancia obtenida por invertir $"+dineroInvertido+" despues de un año es de $"+ganancia);
	}
}