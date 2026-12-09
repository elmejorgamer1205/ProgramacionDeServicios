package RA1.Ejercicio4;

import java.io.*;

public class PadreIO {
    public static void main(String[] args) throws Exception {
        ProcessBuilder pb = new ProcessBuilder("java", "HijoIO");
        Process proceso = pb.start();

        OutputStream os = proceso.getOutputStream();
        os.write("10\n".getBytes());
        os.flush();

        BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
        String resultado = br.readLine();
        System.out.println("El hijo devolvió calculado por E/S: " + resultado);

        proceso.waitFor();
    }
}