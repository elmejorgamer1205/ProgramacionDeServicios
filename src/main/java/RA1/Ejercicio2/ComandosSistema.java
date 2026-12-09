package RA1.Ejercicio2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ComandosSistema {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("ipconfig");
        try {
            Process proceso = pb.start();

            BufferedReader readerSalida = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String lineaSalida;
            System.out.println("--- SALIDA ESTÁNDAR ---");
            while ((lineaSalida = readerSalida.readLine()) != null) {
                System.out.println(lineaSalida);
            }

            BufferedReader readerError = new BufferedReader(new InputStreamReader(proceso.getErrorStream()));
            String lineaError;
            System.out.println("\n--- SALIDA DE ERRORES ---");
            while ((lineaError = readerError.readLine()) != null) {
                System.err.println(lineaError);
            }

            int exitCode = proceso.waitFor();
            System.out.println("\nCódigo de salida: " + exitCode);
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al ejecutar el comando: " + e.getMessage());
        }
    }
}