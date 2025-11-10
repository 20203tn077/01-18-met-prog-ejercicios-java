import java.util.Scanner;

public class Secuencial_Ejercicio12{
	public static void main(String[]args){
		double INCREMENTO=0.25,salario;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa realiza un aumento del 25% al salario de un trabajador y muestra el nuevo salario ya con el aumento.\n");
		System.out.println("Ingrese su salario actual:\n");
		salario=sc.nextDouble();
		salario=salario+salario*INCREMENTO;
		System.out.println("\nSu nuevo salario es de $"+salario);
	}
}