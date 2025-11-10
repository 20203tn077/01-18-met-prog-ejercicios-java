import java.util.Scanner;

public class Secuencial_Ejercicio11{
	public static void main(String[]args){
		double cal1,cal2,cal3,prom;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula el promedio final en la materia de Metodología a partir de las calificaciones de 3 parciales.\n");
		System.out.println("Ingrese su calificación del primer parcial:\n");
		cal1=sc.nextDouble();
		System.out.println("\nIngrese su calificación del segundo parcial:\n");
		cal2=sc.nextDouble();
		System.out.println("\nIngrese su calificación del tercer parcial:\n");
		cal3=sc.nextDouble();
		prom=(cal1+cal2+cal3)/3;
		System.out.println("\nSu promedio final en la materia de Metodología es: "+prom);
	}
}
