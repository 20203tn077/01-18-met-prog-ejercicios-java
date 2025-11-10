import java.util.Scanner;

public class Secuencial_Ejercicio13{
	public static void main(String[]args){
		double PI=3.14159,radio,area;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula el área de un círculo a partir de su radio.\n");
		System.out.println("Ingrese el radio del círculo\n");
		radio=sc.nextDouble();
		area=PI*radio*radio;
		System.out.println("\nEl área del círculo es: "+area);
	}
}