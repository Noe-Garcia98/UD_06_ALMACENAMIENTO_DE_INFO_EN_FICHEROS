package plaiaundiFicheros;
import java.io.*;
import java.util.Scanner;
import java.util.InputMismatchException;
public class AlmacenarUnFichero {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int cantidad = 0;
		boolean registro = false;
		
		System.out.println("=========================");
		System.out.println("REGISTRO DE CORREOS");
		System.out.println("=========================");
		System.out.println("Indica numero de correos a registrar");
		do {
			// CANTIDAD DE CORREOS A REGISTRAR
		try {
		int entrada = sc.nextInt();
		cantidad = entrada;
		if (cantidad <= 0 ) {
			System.out.println("Introduce un número entero mayor que 0");
		} else {
			System.out.println("¡Nº de correos registrado correctamente!");
			
			int[] correosRegistrados = new int[cantidad];
			
			registro = true;
			break;
		}
		} 
		catch (InputMismatchException e ) {
			System.out.println("Debes introducir un número entero.");
			sc.nextLine();
		}
		}while (!registro);
		
		sc.close();
	}
}