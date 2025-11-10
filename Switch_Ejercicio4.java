import java.util.Scanner;

public class Switch_Ejercicio4{
	public static void main(String[]args){
		char respuesta;
		String cuatrimestre="\0", carrera="0", turno="0";
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEste programa muestra el turno, cuatrimestre y carrera que cursa un alumno.\n");
		System.out.println("¿Desea iniciar el programa? (S/N)\n");
		respuesta=sc.next().charAt(0);
		if((respuesta!='N')&&(respuesta!='n')&&(respuesta!='S')&&(respuesta!='s')){
			System.out.println("\nLa opción ingrasada no es valida.");
		}
		if((respuesta=='S')||(respuesta=='s')){
			System.out.println("\nUniversidad Tecnológica Emiliano Zapata del Estado de Morelos\n");
			System.out.println("Seleccione la opción que corresponda al cuatrimestre que cursa:\n");
			System.out.println("1) Primer cuatrimestre");
			System.out.println("2) Segundo cuatrimestre");
			System.out.println("3) Tercer cuatrimestre");
			System.out.println("4) Cuarto cuatrimestre");
			System.out.println("5) Quinto cuatrimestre");
			System.out.println("6) Sexto cuatrimestre\n");
			respuesta=sc.next().charAt(0);
			if((respuesta!='1')&&(respuesta!='2')&&(respuesta!='3')&&(respuesta!='4')&&(respuesta!='5')&&(respuesta!='6')){
				System.out.println("\nLa opción seleccionada no es valida.");
			}
			switch(respuesta){
				case '1':
					cuatrimestre="primer";
					break;
				case '2':
					cuatrimestre="segundo";
					break;
				case '3':
					cuatrimestre="tercer";
					break;
				case '4':
					cuatrimestre="cuarto";
					break;
				case '5':
					cuatrimestre="quinto";
					break;
				case '6':
					cuatrimestre="sexto";
					break;
			}
			if((respuesta=='1')||(respuesta=='2')||(respuesta=='3')||(respuesta=='4')||(respuesta=='5')||(respuesta=='6')){
				System.out.println("\nSeleccione una opción:\n");
				System.out.println("Seleccione la opción que corresponda la carrera que cursa:\n");
				System.out.println("1) Desarrollo de Software Multiplataforma");
				System.out.println("2) Terapia Física");
				System.out.println("3) Mantenimiento Industrial");
				System.out.println("4) Diseño Digital");
				System.out.println("5) Desarrollo de Negocios");
				System.out.println("6) Nanotecnología");
				respuesta=sc.next().charAt(0);
				if((respuesta!='1')&&(respuesta!='2')&&(respuesta!='3')&&(respuesta!='4')&&(respuesta!='5')&&(respuesta!='6')){
					System.out.println("\nLa opción seleccionada no es valida.");
				}
				switch(respuesta){
					case '1':
						carrera="Desarrollo de Software Multiplataforma";
						break;
					case '2':
						carrera="Terapia Física";
						break;
					case '3':
						carrera="Mantenimiento Industrial";
						break;
					case '4':
						carrera="Diseño Digital";
						break;
					case '5':
						carrera="Desarrollo de Negocios";
						break;
					case '6':
						carrera="Nanotecnología";
						break;
				}
				if((respuesta=='1')||(respuesta=='2')||(respuesta=='3')||(respuesta=='4')||(respuesta=='5')||(respuesta=='6')){
					System.out.println("\nSeleccione una opción:\n");
					System.out.println("Seleccione la opción que corresponda al turno en el que asiste a clases:\n");
					System.out.println("1) Turno matutino");
					System.out.println("2) Turno vespertino");
					respuesta=sc.next().charAt(0);
					if((respuesta!='1')&&(respuesta!='2')){
						System.out.println("\nLa opción seleccionada no es valida.");
					}
					switch(respuesta){
						case '1':
							turno="matutino";
							break;
						case '2':
							turno="vespertino\n";
							break;
					}
					if((respuesta=='1')||(respuesta=='2')){
						System.out.println("\nUsted cursa el "+cuatrimestre+" cuatrimestre de la carrera de "+carrera+" en el turno "+turno+".");
					}
				}
			}
		}
	}
}