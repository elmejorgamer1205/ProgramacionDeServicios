package RA1.Ejercicio12;

import java.io.*;
import java.util.*;

public class Principal {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Debe indicar el límite superior. Ejemplo: java Principal 1000000");
            return;
        }

        String classpath = System.getProperty("java.class.path");
        long limite = Long.parseLong(args[0]);
        int numTrabajadores = 4;
        long tamanoBloque = limite / numTrabajadores;
        List<Process> procesos = new ArrayList<>();
        long inicioTotal = System.currentTimeMillis();
        System.out.println("=== PROCESAMIENTO PARALELO ===\n");
        try {
            for (int i = 0; i < numTrabajadores; i++) {
                long inicioIntervalo = (i * tamanoBloque) + 1;
                long finIntervalo = (i == numTrabajadores - 1) ? limite : (inicioIntervalo + tamanoBloque - 1);

                procesos.add(new ProcessBuilder(
                        "java", "-cp", classpath, Trabajador.class.getName(),
                        String.valueOf(inicioIntervalo), String.valueOf(finIntervalo)
                ).redirectError(ProcessBuilder.Redirect.INHERIT).start());
            }

            long totalPares = 0, totalImpares = 0, sumaTotal = 0;
            int numWorker = 1;
            for (Process p : procesos) {
                BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
                String linea = br.readLine();

                if (linea != null) {
                    String[] datos = linea.split(",");
                    totalPares += Long.parseLong(datos[0]);
                    totalImpares += Long.parseLong(datos[1]);
                    sumaTotal += Long.parseLong(datos[2]);
                }

                p.waitFor();
                System.out.println("Trabajador " + numWorker + " finalizado");
                numWorker++;
            }

            long tiempoFinal = System.currentTimeMillis() - inicioTotal;
            System.out.println("\nRESULTADO GLOBAL");
            System.out.println("----------------");
            System.out.println("Pares: " + totalPares);
            System.out.println("Impares: " + totalImpares);
            System.out.println("Suma total: " + sumaTotal);
            System.out.println("\nTiempo: " + tiempoFinal + " ms");

        } catch (IOException | InterruptedException e) {
            System.err.println("Error en el sistema concurrente: " + e.getMessage());
        }
    }
}