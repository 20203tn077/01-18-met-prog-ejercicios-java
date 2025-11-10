import java.util.Scanner;

public class Switch_Ejercicio5{
	public static void main(String[]args){
		char respuesta;
		String premio="\0";
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa muesta a una persona el premio de haya ganado por participar en la tombola de un supermercado, el premio varia dependiendo el sexo de la persona y número que contenga la bola que sacó de la tombola.\n");
		System.out.println("¿Desea ingresar al programa? (S/N)\n");
		respuesta=sc.next().charAt(0);
		if((respuesta!='N')&&(respuesta!='n')&&(respuesta!='S')&&(respuesta!='s')){
			System.out.println("\nLa opción ingresada no es valida.");
		}
		if((respuesta=='S')||(respuesta=='s')){
			System.out.println("\nIngrese su sexo (H/M)\n");
			respuesta=sc.next().charAt(0);
			if((respuesta!='H')&&(respuesta!='h')&&(respuesta!='M')&&(respuesta!='m')){
				System.out.println("\nLa opción ingresada no es valida.");
			}
			else{
				System.out.println("\nIngrese el número que contiene su bola:\n");
				if((respuesta=='H')||(respuesta=='h')){
					respuesta=sc.next().charAt(0);
					switch(respuesta){
						case '1':
							premio="un desodorante";
							break;
						case '2':
							premio="un SixPack de cerveza";
							break;
						case '3':
							premio="una playera";
							break;
						case '4':
							premio="una rasuradora";
							break;
						case '5':
							premio="una sudadera";
							break;
					}
				}
				else{
					respuesta=sc.next().charAt(0);
					switch(respuesta){
						case '1':
							premio="una loción";
							break;
						case '2':
							premio="una blusa";
							break;
						case '3':
							premio="una crema facial";
							break;
						case '4':
							premio="una plancha";
							break;
						case '5':
							premio="un barniz de uñas";
							break;
					}
				}
				if((respuesta=='1')||(respuesta=='2')||(respuesta=='3')||(respuesta=='4')||(respuesta=='5')){
					System.out.println("\n¡Felicidades! Usted ha ganado "+premio+".");
				}
				else{
					System.out.println("\nLo siento, usted no ha ganado nada. ¡Siga participando!");
				}
			}
		}
	}
}