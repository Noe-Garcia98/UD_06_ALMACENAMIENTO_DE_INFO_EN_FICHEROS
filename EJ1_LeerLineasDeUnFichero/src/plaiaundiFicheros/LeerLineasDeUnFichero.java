package plaiaundiFicheros;

import java.io.*;

public class LeerLineasDeUnFichero {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		File fCorreos = new File("correos.txt.txt");
		BufferedReader bfCorreos = new BufferedReader(new FileReader(fCorreos));
		
		String linea;
		
		while ((linea = bfCorreos.readLine()) != null) {
			System.out.println(linea);
		}
		
		bfCorreos.close();
		
		System.out.println("FIN");
	}

}
