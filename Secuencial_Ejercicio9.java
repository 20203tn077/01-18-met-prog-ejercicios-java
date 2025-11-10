import java.util.Scanner;

public class Secuencial_Ejercicio9{
	public static void main(String[]args){
		Double totalAPagar, descuento;
		descuento=0.15;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa realiza un descuento del 15% al total a pagar por una compra, además muestra el descuento que se realizó\n");
		System.out.println("Ingrese su total a pagar:\n");
		totalAPagar=sc.nextDouble();
		descuento=totalAPagar*descuento;
		totalAPagar=totalAPagar-descuento;
		System.out.println("\nSu total a pagar es de $"+totalAPagar+", se le realizó un descuento de $"+descuento);
		
	}
}