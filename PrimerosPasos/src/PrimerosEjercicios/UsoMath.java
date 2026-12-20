package PrimerosEjercicios;
import java.math.BigInteger;
public class UsoMath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// EN la salida obliga a devolver un entero
		int raiz=(int)Math.sqrt(9);
		
		System.out.println(raiz);
		
		double raiz1=Math.sqrt(9);
		
		System.out.println(raiz1);
		
		int potencia=(int) Math.pow(12,2);
		
		System.out.println(potencia);

		int potencialimite=(int)Math.pow(25,256);
		
		System.out.println(potencialimite);
		
		BigInteger base = BigInteger.valueOf(25);
		
		int exponente =256;
		// existen varios tipos de metodos con el mismo nombre
		BigInteger resultado =base.pow(exponente);
		
		System.out.println(resultado);
		//Casteo para ocupar el metodo necesario
		
		int num1=Math.round( (float)(Math.random()*100));
		
		System.out.println(num1);
		
		//Absolutos
		int absoluto=Math.abs(-68);
		
		System.out.println(absoluto);
	}

}
