package RA1.Ejercicio4;

import java.io.*;

public class PadreIO {
    public static void main(String[] args) throws Exception {
        String classpath = System.getProperty("java.class.path");

        ProcessBuilder pb = new ProcessBuilder("java", "-cp", classpath, "RA1.Ejercicio4.HijoIO");
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);

        Process proceso = pb.start();

        OutputStream os = proceso.getOutputStream();
        os.write("10\n".getBytes());
        os.flush();
        os.close();

        BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
        String resultado = br.readLine();
        System.out.println("El hijo devolvió calculado por E/S: " + resultado);

        proceso.waitFor();
    }
}