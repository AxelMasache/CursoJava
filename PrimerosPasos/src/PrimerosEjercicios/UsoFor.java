package PrimerosEjercicios;

import javax.swing.JOptionPane;

public class UsoFor {
	public static void main(String[]args) {
		
		for(int i=0;i<10;i++) {
			
			System.out.println("Empieza la cuenta:"+ i);
			
		}
		
		for(int i=10;i>0;i--) {
			
			System.out.println("Empieza la cuenta regresiva:"+ i);
			
		}
		
		String mail=JOptionPane.showInputDialog("Ingrese su correo");
		boolean arroba=false;
		
		for(int i=0;i<mail.length();i++) {
			
			if(mail.charAt(i)=='@') arroba=true;
		}
		
		if(arroba==true) System.out.println("Mail correcto");
		
		else System.out.println("mail incorrecto");
	}
}
