package PrimerosEjercicios;

import javax.swing.JOptionPane;

public class EjercicioPesoIdeal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Vamos a calcular tu peso ideal");
		String generoH ="H";
		String generoM="M";
		String genero_usuario="";	
		int altura;
		
		int pesoideal;
		do{
			System.out.println("Hola");
			genero_usuario=JOptionPane.showInputDialog("Selecciona tu genero H para hombres y M para pujeres");
			
			if(genero_usuario.equalsIgnoreCase("H")) {
				altura=Integer.parseInt(JOptionPane.showInputDialog("Escribe tu altura en cm"));
				pesoideal=altura-110;
				System.out.println("Tu peso ideal es :"+pesoideal);
			}else if(genero_usuario.equalsIgnoreCase("M")){
				altura=Integer.parseInt(JOptionPane.showInputDialog("Escribe tu altura en cm"));
				pesoideal=altura-120;
				System.out.println("Tu peso ideal es :"+pesoideal);
			}
			
			
		}while(genero_usuario.equalsIgnoreCase("H")==false&& genero_usuario.equalsIgnoreCase("M")==false);

	}

}
