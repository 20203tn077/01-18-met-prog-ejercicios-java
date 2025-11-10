import java.util.Scanner;

public class Secuencial_Ejercicio2{
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
		String nombre;
		System.out.println("\nEste programa le saluda después de ingresar un nombre.\n");
		System.out.println("Ingrese su nombre:\n");
		nombre=sc.next();
		System.out.println("\nBonjour "+nombre);
	}
}
