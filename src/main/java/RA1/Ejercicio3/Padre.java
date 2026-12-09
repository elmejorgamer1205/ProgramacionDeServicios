package RA1.Ejercicio3;

public class Padre {
    public static void main(String[] args) throws Exception {
        ProcessBuilder pb = new ProcessBuilder("java", "Hijo", "10");
        Process proceso = pb.start();
        int resultado = proceso.waitFor();
        System.out.println("El hijo devolvió (10^2): " + resultado);
    }
}