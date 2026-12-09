package RA1.Ejercicio8;

import java.util.ArrayList;
import java.util.List;

public class PrincipalEj8 {
    public static void main(String[] args) throws Exception {
        String classpath = System.getProperty("java.class.path");
        int[] numeros = {10, 20, 30, 40, 50};
        List<Process> procesos = new ArrayList<>();

        for (int num : numeros) {
            Process p = new ProcessBuilder("java", "-cp", classpath, "RA1.Ejercicio8.Calculadora", String.valueOf(num))
                    .inheritIO()
                    .start();
            procesos.add(p);
        }

        for (Process p : procesos) {
            p.waitFor();
        }
        System.out.println("Todos los procesos han terminado.");
    }
}