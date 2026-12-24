package PrimerosEjercicios;

import java.util.Scanner;
public class CondicionalIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Ingresa tu edad porfavor");
		
		int edad = entrada.nextInt();
		
		if(edad>=65) {
			System.out.println("Eres de la tercera edad");
		}else if(edad>=18) {
			System.out.println("Eres mayor de edad");
		}else {
			System.out.println("Eres menor de edad");
		}
		
		entrada.close();

	}

}
