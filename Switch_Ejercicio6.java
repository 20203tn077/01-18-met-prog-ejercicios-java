import java.util.Scanner;

public class Switch_Ejercicio6{
	public static void main(String[]args){
		char respuesta;
		String auto="\0", color="\0";
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa permite elegir un tipo y color de vehículo,  después muestra la combinación elegida.\n");
		System.out.println("¿Desea iniciar el programa? (S/N)\n");
		respuesta=sc.next().charAt(0);
		if((respuesta!='S')&&(respuesta!='s')&&(respuesta!='N')&&(respuesta!='n')){
			System.out.println("La opción ingresada no es valida");
		}
		System.out.println("\nSeleccione un tipo de vehículo:\n");
		System.out.println("1) Auto");
		System.out.println("2) Camioneta");
		System.out.println("3) Vagoneta\n");
		respuesta=sc.next().charAt(0);
		if((respuesta!='1')&&(respuesta!='2')&&(respuesta!='3')){
			System.out.println("\nLa opción ingresada no es valida");
		}
		switch(respuesta){
			case '1':
				auto="Un auto";
				break;
			case '2':
				auto="Una camioneta";
				break;
			case '3':
				auto="Una vagoneta";
				break;
		}
		if((respuesta=='1')||(respuesta=='2')||(respuesta=='3')){
			System.out.println("\nSeleccione un color para el vehículo:\n");
			System.out.println("1) Negro");
			System.out.println("2) Blanco");
			System.out.println("3) Rojo\n");
			respuesta=sc.next().charAt(0);
			if((respuesta!='1')&&(respuesta!='2')&&(respuesta!='3')){
				System.out.println("\nLa opción ingresada no es valida");
			}
        }
		switch(respuesta){
			case '1':
				color="negro";
				break;
			case '2':
				color="blanco";
				break;
			case '3':
				color="rojo";
				break;
			}
			if((respuesta=='1')||(respuesta=='2')||(respuesta=='3')){
				System.out.println("\nSu selección es: "+auto+" color "+color);
			}
		}
	}
}
