import java.util.Scanner;

public class Secuencial_Ejercicio5{
	public static void main(String[]args){
		double PRECIO=13.5, kilos, totalAPagar;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste progrma calcula el total a pagar tras realizar una compra de tortillas.\n");
		System.out.println("Ingrese el número de kilos de tortilla comprados:\n");
		kilos=sc.nextDouble();
		totalAPagar=kilos*PRECIO;
		System.out.println("\nEl total a pagar por "+kilos+" kilos de tortilla es de $"+totalAPagar);
	}
}
