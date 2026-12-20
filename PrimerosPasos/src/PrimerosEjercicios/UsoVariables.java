package PrimerosEjercicios;

public class UsoVariables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Declaracion de variable
		byte edad;
		
		// Inferencia de tipos en una sola linea 
		var edad2= 18;
		// Inicializacion variable
		edad = 24;
		
		// Uso de la variable 
		System.out.println(edad);
		System.out.println(edad2);
		/*
		 * Comentarios 
		 * Para mas de una linea
		 * */
		
		//Operadores Logicos
		
		int edadp =15;
		edadp++;
		
		edadp+=10;
		
		System.out.println(edadp);
		
		
		//moulo
		
		double num1=7;
		double num2=15;
		
		System.out.println(num1%num2);
		
		
		//Division de enteros Java
		
		int div1=5;
		int div2=2;
		
		double resultado = div1/div2;
		
		System.out.println(resultado);
		
		//Division correcta double
		
		int div3=5;
		double div4=2;
		
		// Almenos uno debe ser double
		
		double resultado2=div3/div4;
		
		System.out.println(resultado2);
		
		
		//Concatenar 
		
		String nombre="Axel Tiene"; 
		//  El mas une las variables guradadas en mmemoria  esto se denomina concatenacion.
		System.out.println(nombre+resultado2);
		
		
		//Declaracion multiple de variable
		
		int operador1=15, operador2=25, resultado4=operador1+operador2;
		
		/*
		operador1=15;
		operador2=25;
		resultado4=operador1+operador2;
		*/
		System.out.println(resultado4);
		
		
	}
	
	

}
