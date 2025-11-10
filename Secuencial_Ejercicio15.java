import java.util.Scanner;

public class Secuencial_Ejercicio15{
	public static void main(String[]args){
		double metros,pies=3.28084,pulgadas=39.3701;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa convierte una longitud ingresada en metros a pies y pulgadas\n");
		System.out.println("Ingrese una longitud en metros:\n");
		metros=sc.nextDouble();
		pies=pies*metros;
		pulgadas=pulgadas*metros;
		System.out.println("\n"+metros+" metros equivalen a "+pies+" pies o "+pulgadas+" pulgadas.");
	}
}