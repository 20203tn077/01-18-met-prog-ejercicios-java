import java.util.Scanner;

public class Secuencial_Ejercicio4{
	public static void main(String[]args){
		int edad, anioDeNacimiento,  ANIO_ACTUAL=2018;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula su edad a partir de su año de nacimiento, por favor ingrese los datos que se le solicitan\n");
		System.out.println("Ingrese su año de nacimiento\n");
		anioDeNacimiento=sc.nextInt();
		edad=ANIO_ACTUAL-anioDeNacimiento;
		System.out.println("\nSu edad es: "+edad);	
	}
}
