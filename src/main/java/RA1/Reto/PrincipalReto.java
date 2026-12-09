package RA1.Reto;


import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;


public class PrincipalReto {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Uso incorrecto. Ejemplo: java PrincipalReto ./documentos");
            System.exit(1);
        }
        String rutaCarpeta = args[0];
        File carpeta = new File(rutaCarpeta);
        if (!carpeta.exists() || !carpeta.isDirectory()) {
            System.err.println("Error: La ruta proporcionada no existe o no es una carpeta.");
            System.exit(1);
        }
        File[] archivos = carpeta.listFiles(File::isFile);
        if (archivos == null || archivos.length == 0) {
            System.err.println("La carpeta está vacía o no contiene archivos de texto.");
            System.exit(0);
        }
        int numProcesos = 3;
        long tiempoInicio = System.currentTimeMillis();
        List<Process> procesosEnEjecucion = new ArrayList<>();
        String classpath = System.getProperty("java.class.path");


        try {
            for (int i = 0; i < numProcesos; i++) {
                List<String> comando = new ArrayList<>();
                comando.add("java");
                comando.add("-cp");
                comando.add(classpath);
                comando.add("RetoFinal.TrabajadorArchivos");
                boolean tieneArchivos = false;
                for (int j = i; j < archivos.length; j += numProcesos) {
                    comando.add(archivos[j].getAbsolutePath());
                    tieneArchivos = true;
                }
                if (tieneArchivos) {
                    ProcessBuilder pb = new ProcessBuilder(comando);
                    pb.redirectError(ProcessBuilder.Redirect.INHERIT);
                    procesosEnEjecucion.add(pb.start());
                }
            }
            long totalArchivos = 0, totalLineas = 0, totalPalabras = 0, totalCaracteres = 0;
            for (Process p : procesosEnEjecucion) {
                BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
                String salida = br.readLine();
                if (salida != null && !salida.isEmpty()) {
                    String[] datos = salida.split(",");
                    totalArchivos += Long.parseLong(datos[0]);
                    totalLineas += Long.parseLong(datos[1]);
                    totalPalabras += Long.parseLong(datos[2]);
                    totalCaracteres += Long.parseLong(datos[3]);
                }
                int codigoSalida = p.waitFor();
                if (codigoSalida != 0) {
                    System.err.println("Un proceso terminó con un error (código " + codigoSalida + ")");
                }
            }
            long tiempoTotal = System.currentTimeMillis() - tiempoInicio;


            System.out.println("\n========== RESUMEN ==========");
            System.out.println("Archivos procesados: " + totalArchivos);
            System.out.println("Líneas:              " + totalLineas);
            System.out.println("Palabras:            " + totalPalabras);
            System.out.println("Caracteres:          " + totalCaracteres);
            System.out.println("Procesos utilizados: " + procesosEnEjecucion.size());
            System.out.println("Tiempo total:        " + tiempoTotal + " ms");
            System.out.println("==============================");
        } catch (Exception e) {
            System.err.println("Se produjo un error durante la ejecución paralela: " + e.getMessage());
        }
    }
}
