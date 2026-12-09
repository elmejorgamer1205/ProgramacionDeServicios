package RA1.Reto;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class TrabajadorArchivos {
    public static void main(String[] args) {
        int archivosProcesados = 0;
        long lineas = 0;
        long palabras = 0;
        long caracteres = 0;
        for (String ruta : args) {
            File archivo = new File(ruta);
            if (!archivo.exists() || !archivo.isFile() || !archivo.canRead()) {
                System.err.println("Error: No se puede leer el archivo " + ruta);
                continue;
            }
            archivosProcesados++;
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String lineaTexto;
                while ((lineaTexto = br.readLine()) != null) {
                    lineas++;
                    caracteres += lineaTexto.length();
                    String[] palabrasArray = lineaTexto.trim().split("\\s+");
                    if (palabrasArray.length > 0 && !palabrasArray[0].isEmpty()) {
                        palabras += palabrasArray.length;
                    }
                }
            } catch (IOException e) {
                System.err.println("Error de lectura en " + ruta + ": " + e.getMessage());
            }
        }
        System.out.println(archivosProcesados + "," + lineas + "," + palabras + "," + caracteres);
    }
}
