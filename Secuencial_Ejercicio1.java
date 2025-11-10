import java.util.Scanner;

public class Secuencial_Ejercicio1{
	public static void main(String[]args){
		int num1,num2,resultado;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula y muestra el resultado de la suma entre dos números.");
		System.out.println("Ingrese el primer número:\n");
		num1=sc.nextInt();
		System.out.println("\nIngrese el segundo número:\n");
		num2=sc.nextInt();
		resultado=num1+num2;
		System.out.println("\nEl resultado de la suma entre "+num1+" y "+num2+" es: "+resultado);
	}
}
