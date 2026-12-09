package RA1.Ejercicio5;

public class LanzadorEj5 {
    public static void main(String[] args) throws Exception {
        String classpath = System.getProperty("java.class.path");

        Process pA = new ProcessBuilder("java", "-cp", classpath, "RA1.Ejercicio5.TareaDormilona", "A", "5").inheritIO().start();
        Process pB = new ProcessBuilder("java", "-cp", classpath, "RA1.Ejercicio5.TareaDormilona", "B", "3").inheritIO().start();
        Process pC = new ProcessBuilder("java", "-cp", classpath, "RA1.Ejercicio5.TareaDormilona", "C", "2").inheritIO().start();

        pA.waitFor();
        pB.waitFor();
        pC.waitFor();
        System.out.println("Todos los procesos han finalizado.");
    }
}