package PrimerosEjercicios;

import java.util.Scanner;

public class NuevoUsoSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Ingresa un dia de la semana");
		
		String dia_semana = entrada.nextLine();
		
		String resultado =switch(dia_semana) {
		
		case "Lunes","Martes","Miercoles","Jueves","Viernes" ->"Laborable";
	
		case "Sabdo","Domingo" ->"Festivo";
		
		
		default ->{
			System.out.println("Procesando . . . ");
			 yield "Dia Invalido";
			}
		};
		System.out.println(resultado);

	}

}
