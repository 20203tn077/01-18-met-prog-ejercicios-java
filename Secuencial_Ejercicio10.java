import java.util.Scanner;

public class Secuencial_Ejercicio10{
	public static void main(String[]args){
		double numeroDeHombres, numeroDeMujeres;
		Scanner sc=new Scanner(System.in);
		double porcentajeDeHombres, porcentajeDeMujeres;
		System.out.println("\nEste programa calcula el porcentaje de hombres y mujeres dentro de un grupo.\n");
		System.out.println("Ingrese el número de hombres que hay en el grupo:\n");
		numeroDeHombres=sc.nextDouble();
		System.out.println("\nIngrese el número de mujeres que hay en el grupo:\n");
		numeroDeMujeres=sc.nextDouble();
		porcentajeDeHombres=numeroDeHombres*100/(numeroDeHombres+numeroDeMujeres);
		porcentajeDeMujeres=numeroDeMujeres*100/(numeroDeMujeres+numeroDeHombres);
		System.out.println("\nEn el grupo hay un "+porcentajeDeHombres+"% de hombres y un "+porcentajeDeMujeres+"% de mujeres.");		
	}
}
