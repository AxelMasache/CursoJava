package PrimerosEjercicios;

import javax.swing.*;

public class EntradaDatos2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String nombre_ususario=JOptionPane.showInputDialog("Introduce tu nombre");
		
		int edad= Integer.parseInt(JOptionPane.showInputDialog("Introduce tu edad "));
		
		double salario =Double.parseDouble(JOptionPane.showInputDialog("Introduce tu salario"));
		
		System.out.println("Tu nombre es "+nombre_ususario+" y el año que vienes tendras : "+(edad+1)+" años Tu salario es:"+salario);
		
		System.out.println(((Object)edad).getClass().getSimpleName());

	}

}
