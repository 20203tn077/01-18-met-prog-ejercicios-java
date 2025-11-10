import java.util.Scanner;

public class Secuencial_Ejercicio16{
	public static void main(String[]args){
		double kilos,gramos=1000,toneladas=0.001;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa convierte un peso ingresado en kilos a gramos y toneladas\n");
		System.out.println("Ingrese un peso en kilos:\n");
		kilos=sc.nextDouble();
		gramos=gramos*kilos;
		toneladas=toneladas*kilos;
		System.out.println("\n"+kilos+" kilos equivalen a "+gramos+" gramos o "+toneladas+" toneladas.");
	}
}