package plaiaundiFicheros;
import java.io.*;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.time.format.*; // esta es para definir el formato que tendran las fechas.
import java.time.*; // esta es para convertir un texto en una fecha.

public class AñadirContenidoAlFichero {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// DateTimeFormatter es una clase.	
		// .ofPattern() sirve para definir el formato que tendrá una fecha.
		// Se utiliza MM en mayúscula para representar los meses
		// y mm en minúscula para representar los minutos.
		
		// DEFINICION DE LA FECHA Y LA HORA
		
		// Definicion del formato de la fecha para convertirlo de texto a fecha y de la hora para lo mismo.
		DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
				
		// DEFINICION DE LAS VARIABLES 
		
		int cantidad = 0;
		boolean registro = false;
		int numCorreo = 0;
		String remitente;
		String asunto;
		String contenido;
		String destinatario;
		
		// Se define la variable que va a contener la fecha la de la hora, null es para definirla vacia (no se puede poner "" porque da error).
		LocalDate fechaCorreo = null;
		LocalTime horaCorreo = null;
		
		
		System.out.println("=========================");
		System.out.println("REGISTRO DE CORREOS");
		System.out.println("=========================");
		System.out.println("Indica numero de correos a registrar");
		
		// PARA ESCRIBIR EN EL FICHERO
		
		try (BufferedWriter bw = new BufferedWriter(
		        new FileWriter("correos3.txt", true))) {
			
			do {
				// CANTIDAD DE CORREOS A REGISTRAR
			try {
				int entrada = sc.nextInt();
				sc.nextLine(); // enter para que funcione
				cantidad = entrada;
				if (cantidad <= 0 ) {
					System.out.println("Introduce un número entero mayor que 0");
				} else {
					System.out.println("¡Nº de correos registrado correctamente!");
					System.out.println("Total cantidad de correos: " + cantidad);
					
						System.out.println("=================");
						System.out.println("REGISTRO DE DATOS");
						System.out.println("=================");
						
						do {
							
							System.out.println("Correo " + (numCorreo + 1));
							
							// INTRODUCCION DE LA FECHA DEL CORREO
							
							fechaCorreo = null;
							
							do {
								System.out.println("Introduce la fecha del correo en este formato: YYYY-MM-DD");
								try {
									String entrada2 = sc.nextLine(); // primero recogemos la fecha como texto
									fechaCorreo = LocalDate.parse(entrada2, formatoFecha); // la pasamos a fecha
									System.out.println("Fecha introducida correctamente!");
									break;
								} catch (DateTimeParseException e) {
									System.out.println("Formato de fecha incorrecto. Debe tener este formato: YYYY-MM-DD.");
								}
								
							} while (true);
								
							// INTRODUCCION DE LA HORA
									
							horaCorreo = null;
							
							do {
								System.out.println("Introduce la hora en este formato: HH:MM");
								try {
									String entrada3 = sc.nextLine();
									horaCorreo = LocalTime.parse(entrada3, formatoHora);
									System.out.println("Hora introducida correctamente!");
									break;
								
								} catch (DateTimeParseException e) {
									System.out.println("Formato de la hora incorrecto. Debe tener este formato: HH:MM.");
								}
							} while (true);
											
							// REMITENTE
											
							do {
								System.out.println("Introduce el remitente");
								String entrada4 = sc.nextLine();
								if (entrada4.isBlank()) {
									System.out.println("El remitente no puede estar en blanco");
								} else {
									remitente = entrada4;
									System.out.println("Remitente introducido correctamente!");
									break;
								}
							} while (true);
											
							// DESTINATARIO
											 
							do {
								System.out.println("Introduce el destinatario");
								String entrada5 = sc.nextLine();
									if (entrada5.isBlank()) {
										System.out.println("El destinatario no puede estar en blanco");
									} else {
										destinatario = entrada5;
										System.out.println("Destinatario introducido correctamente!");
										break;	
									}
							} while (true);
												 
							// ASUNTO
													 
							do {
								System.out.println("Introduce el asunto");
								String entrada6 = sc.nextLine();
									if (entrada6.isBlank()) {
										System.out.println("El asunto no puede estar en blanco");
									} else {
										asunto = entrada6;
										System.out.println("Asunto introducido correctamente!");
										break;
									}
							} while (true);
											
							// CONTENIDO
											 
							do {
								System.out.println("Introduce el contenido");
								String entrada7 = sc.nextLine();
									if (entrada7.isBlank()) {
										System.out.println("El contenido no puede estar en blanco");
									} else {
										contenido = entrada7;
										System.out.println("Contenido introducido correctamente!");
										break;
									}
							} while (true);
							
							// ASTERISCOS
							
							System.out.println("******************");
							
	
							// ESCRIBIR LOS DATOS EN EL FICHERO
	
							bw.write("Fecha: " + fechaCorreo.format(formatoFecha));
							bw.newLine();
	
							bw.write("Hora: " + horaCorreo.format(formatoHora));
							bw.newLine();
	
							bw.write("para:" + destinatario);
							bw.newLine();
	
							bw.write("de:" + remitente);
							bw.newLine();
	
							bw.write("asunto:" + asunto);
							bw.newLine();
	
							bw.write("contenido:" + contenido);
							bw.newLine();
	
							bw.write("******************");
							bw.newLine();
	
							
							numCorreo++;
							
						} while (numCorreo < cantidad);
					registro = true;
					break;
				}
			} 
			catch (InputMismatchException e ) {
				System.out.println("Debes introducir un número entero.");
				sc.nextLine(); // limpiar el buffer
			}
			}while (!registro);
			
		} catch (IOException e) {
		    System.out.println("Error al escribir en el fichero.");
		}
		sc.close();
	}
}