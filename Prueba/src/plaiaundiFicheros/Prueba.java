package plaiaundiFicheros;
import java.io.*;
import java.util.ArrayList;

public class Prueba {

	public static void main(String[] args) throws IOException {
		
		File file = new File("FichTexto2.txt");
		FileWriter filewriter = new FileWriter(file);
		String cadena = "Esto es una prueba con FileWriter";
		
		char[] cadenaComoListaChar = cadena.toCharArray();
		for (int i = 0; i < cadenaComoListaChar.length; i++) {
			filewriter.write(cadenaComoListaChar[i]);
		}
		
		filewriter.append('*');
		filewriter.append('*');
		filewriter.write(cadenaComoListaChar);
		
		String otroTexto = "\nesto es lo ultimo*";
		filewriter.write(otroTexto);
		
		String provincias[] = { "Albacete", "Avila", "Badajoz", "Caceres"};
		filewriter.write("\n");
		for (int i = 0; i<provincias.length; i++) {
			filewriter.write(provincias[i]);
			filewriter.write("\n");
		}
		
		ArrayList<String> nombres = new ArrayList<>();
		nombres.add("Hola,");
		nombres.add("Pa ti");
		nombres.add("mi cola");
		for (String nombre : nombres) {
			filewriter.write(nombre);
			filewriter.append(" ");
		}
		filewriter.append("\n");
		filewriter.write(otroTexto, 0, 5);
		filewriter.write("\n");
		
		PrintWriter pw = new PrintWriter(filewriter);
		for (String nombre : nombres) {
		    pw.print(nombre);
		    pw.print(" ");
		}
		
		filewriter.append("Nombre: ").append("Carlos").append("\n");
		
		filewriter.close();
	}

}
