import java.util.Scanner;

public class Switch_Ejercicio7{
	public static void main(String[]args){
		char respuesta;
		String CLAVE;
		int totalAPagar, boletos;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa permite calcular el precio a pagar por la compra de boletos de cine, el precio varia dependiendo la película\n");
		System.out.println("¿Desea iniciar el programa? (S/N)\n");
		respuesta=sc.next().charAt(0);
		if((respuesta!='S')&&(respuesta!='s')&&(respuesta!='N')&&(respuesta!='n')){
			System.out.println("La opción ingresada no es valida");
		}
		if((respuesta=='S')||(respuesta=='s')){
			System.out.println("Seleccione una película:");
			System.out.println("1) No manches Frida");
			System.out.println("2) La bella y la bestia");
			System.out.println("3) ¿Que paso ayer?\n");
			respuesta=sc.next().chatAt(0);
			if((respuesta!='1')&&(respuesta!='2')&&(respuesta!='3')){
				System.out.println("La opción ingresada no es valida");
			}
			switch(respuesta){
				case '1':
					totalAPagar=30;
					break;
				case '2':
					totalAPagar=40;
					break;
				case '3':
					totalAPagar=50;
					break;
			}
			if((respuesta=='S')||(respuesta=='s')){
				System.out.println("\nIngrese el número de boletos que desea comprar:\n");
				boletos=sc.nextInt();
				totalAPagar=totalAPagar*boletos;
				System.out.println("El total a pagar por "+boletos+" boletos es de $");
			}
		}		
	}
}
