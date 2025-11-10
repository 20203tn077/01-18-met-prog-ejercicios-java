import java.util.Scanner;

public class Switch_Ejercicio1{
	public static void main(String[]args){
		double multiplo=0,area,medida;
		char respuesta;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa calcula el perímetro de una figura geométrica la cual puede ser un cuadrado, triángulo o círculo.\n");
		System.out.println("¿Desea ingresar al programa? (S/N)\n");
		respuesta=sc.next().charAt(0);
		if((respuesta!='N')&&(respuesta!='n')&&(respuesta!='S')&&(respuesta!='s')){
			System.out.println("\nLa opción ingresada no es valida.");
		}
		if((respuesta=='S')||(respuesta=='s')){
			System.out.println("\nSeleccione una opción:\n");
			System.out.println("1) Calcular el perímetro de un cuadrado");
			System.out.println("2) el perímetro de un triángulo");
			System.out.println("3) Calcular el perímetro de un círculo\n");
			respuesta=sc.next().charAt(0);
			switch(respuesta){
				case '1':
					System.out.println("\nIngrese la medida de un lado del cuadrado:\n");
					multiplo=4;
					break;
				case '2':
					System.out.println("\nIngrese la medida de un lado del triángulo:\n");
					multiplo=3;
					break;
				case '3':
					System.out.println("\nIngrese la medida del radio del círculo:\n");
					multiplo=3.14159;
					break;
				default:
					System.out.println("\nLa opción seleccionada no es valida.");
					break;
			}
			if((respuesta=='1')||(respuesta=='2')||(respuesta=='3')){
				medida=sc.nextDouble();
				area=medida*multiplo;
				System.out.println("\nEl área de la figura es:"+area);
			}
		}
	}
}