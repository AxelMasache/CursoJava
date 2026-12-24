package PrimerosEjercicios;

import java.util.Scanner;

public class EntradaDatos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner entrada = new Scanner(System.in);
		
		
		System.out.println("Introduce tu nombre:");
		
		String nombre_usuario = entrada.nextLine();
		
		
		System.out.println("Introduce tu edad");
		int edad = entrada.nextInt();
		
		System.out.println("EL nombre de usuaio es : "+nombre_usuario+" y su edad es :  "+ edad);
		
		entrada.nextLine();
		
		entrada.close();
		
	}

}
