package PrimerosEjercicios;

import javax.swing.JOptionPane;

public class UsoWhile {
	public static void main (String[] args) {
		
		String clave ="Lunes";
		
		String pass="";
		
		while(clave.equals(pass)==false){
			pass=JOptionPane.showInputDialog("iNTRODUCE CONTRASEÑA");
			
			if(clave.equals(pass)==false)System.out.println("Contraseña Incorrecta");
		}
		System.out.println("Acceso Correcto");
	}

}
