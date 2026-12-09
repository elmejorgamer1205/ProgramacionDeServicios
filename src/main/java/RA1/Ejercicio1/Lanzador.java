package RA1.Ejercicio1;

import java.io.IOException;

public class Lanzador {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("notepad.exe");
        try {
            System.out.println("Iniciando el proceso...");
            Process proceso = pb.start();
            System.out.println("Proceso lanzado. PID: " + proceso.pid());
            int exitCode = proceso.waitFor();
            System.out.println("El proceso ha terminado con el código de salida: " + exitCode);
        } catch (IOException | InterruptedException e) {
            System.err.println("Error durante la ejecución del proceso: " + e.getMessage());
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
        }
    }
}