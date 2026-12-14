package Ejercicios.parking1;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class ParkingParte1 {

    private static final int NUM_PLAZAS = 10;
    private static final int NUM_COCHES = 40;

    public static void main(String[] args) {
        String[] plazas = new String[NUM_PLAZAS];
        Semaphore semPlazas = new Semaphore(NUM_PLAZAS, true);
        Semaphore semEntrada = new Semaphore(1, true);
        Semaphore mutexPlazas = new Semaphore(1);

        System.out.println("=== APERTURA DEL PARKING (" + NUM_PLAZAS + " plazas, " + NUM_COCHES + " coches) ===");

        for (int i = 1; i <= NUM_COCHES; i++) {
            String matricula = generarMatriculaUnica(i);
            Thread hiloCoche = new Thread(new Coche(matricula, plazas, semPlazas, semEntrada, mutexPlazas));
            hiloCoche.start();
        }
    }

    private static String generarMatriculaUnica(int id) {
        String letras = "BCDFGHJKLMNPQRSTVWXYZ";
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        char l1 = letras.charAt(rnd.nextInt(letras.length()));
        char l2 = letras.charAt(rnd.nextInt(letras.length()));
        char l3 = letras.charAt(rnd.nextInt(letras.length()));
        return String.format("%04d-%c%c%c", 1000 + id, l1, l2, l3);
    }
}