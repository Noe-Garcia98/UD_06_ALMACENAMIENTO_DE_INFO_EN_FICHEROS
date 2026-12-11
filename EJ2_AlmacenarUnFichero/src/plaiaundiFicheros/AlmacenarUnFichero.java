package plaiaundiFicheros;
import java.io.*;
import java.util.Scanner;
import java.util.InputMismatchException;
public class AlmacenarUnFichero {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int cantidad = 0;
		
		System.out.println("=========================");
		System.out.println("REGISTRO DE CORREOS");
		System.out.println("=========================");
		System.out.println("Indica numero de correos a registrar");
		
		try {
		int entrada = sc.nextInt();
		cantidad = entrada;
		} 
		catch (InputMismatchException e ) {
			System.out.println("Debes introducir un número entero.");
		}
		
		sc.close();
	}

}
