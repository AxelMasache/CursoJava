package PrimerosEjercicios;

import javax.swing.JOptionPane;


public class EjercicioRecopilatorio {

	public static void main(String[] args) {
		
		int numero_misterioso=Math.round( (float)(Math.random()*100));
		int numero_usuario=0;
		int numero_intentos=0;
		
		
		
		System.out.println("Bienvenido al juego de adivinar ");
		System.out.println("Pensare un numero entre el 1 y el 100");
		System.out.println("en cada intento te dire si el numero es mas alto o mas bajo");
		System.out.println("Veamos cuantos intentos necesitas ");
		System.out.println("---- Pensando . . . . ");
		
		do{
			numero_usuario=Integer.parseInt(JOptionPane.showInputDialog("Adivina el numero "));
			
			if(numero_misterioso!=numero_usuario) {
				if(numero_misterioso<numero_usuario){
					System.out.println("El numero misterioso es mas bajo");
				}else {
					System.out.println("El numero misterios es mas Alto");
				}
			}numero_intentos ++;
		}while(numero_misterioso!=numero_usuario);
		System.out.println("Wow Has adivinado que el numero misterioso es "+numero_misterioso+" Y "
				+ "te ha tomado"+numero_intentos+" intentos");
		
		
		
		
	

	}

}
