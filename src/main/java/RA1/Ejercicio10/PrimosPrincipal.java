package RA1.Ejercicio10;

import java.io.*;
import java.util.*;

public class PrimosPrincipal {
    public static void main(String[] args) throws Exception {
        long tiempoInicio = System.currentTimeMillis();
        String classpath = System.getProperty("java.class.path");
        int[][] rangos = {{1, 250000}, {250001, 500000}, {500001, 750000}, {750001, 1000000}};
        List<Process> procesos = new ArrayList<>();

        for (int[] rango : rangos) {
            procesos.add(new ProcessBuilder("java", "-cp", classpath, BuscadorPrimos.class.getName(), String.valueOf(rango[0]), String.valueOf(rango[1]))
                    .redirectError(ProcessBuilder.Redirect.INHERIT)
                    .start());
        }

        int totalPrimos = 0;
        for (Process p : procesos) {
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            totalPrimos += Integer.parseInt(br.readLine());
            p.waitFor();
        }

        long tiempoTotal = System.currentTimeMillis() - tiempoInicio;
        System.out.println("Número de primos encontrados: " + totalPrimos);
        System.out.println("Tiempo empleado: " + tiempoTotal + " ms");
    }
}