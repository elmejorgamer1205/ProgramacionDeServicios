package RA1.Ejercicio9;

import java.io.*;
import java.util.*;

public class CalculadoraPrincipal {
    public static void main(String[] args) throws Exception {
        String classpath = System.getProperty("java.class.path");
        int[][] datos = {{5, 3}, {10, 2}, {20, 4}, {7, 8}};
        List<Process> procesos = new ArrayList<>();

        for (int[] par : datos) {
            Process p = new ProcessBuilder("java", "-cp", classpath, Calculadora.class.getName(), String.valueOf(par[0]), String.valueOf(par[1]))
                    .redirectError(ProcessBuilder.Redirect.INHERIT)
                    .start();
            procesos.add(p);
        }

        int i = 1;
        for (Process p : procesos) {
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            System.out.println("Resultado " + i + ": " + br.readLine());
            p.waitFor();
            i++;
        }
        System.out.println("Todos los procesos han terminado.");
    }
}