package Ejercicios.parking2;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class ParkingParte2 {

    private static final int NUM_PLAZAS = 10;
    private static final int PARES_FURGONETAS = 2;
    private static final int NUM_COCHES = 40;
    private static final int NUM_FURGONETAS = 10;

    public static void main(String[] args) {
        int plazasReservadasFurgos = PARES_FURGONETAS * 2;
        int plazasParaCoches = NUM_PLAZAS - plazasReservadasFurgos;

        String[] plazas = new String[NUM_PLAZAS];

        Semaphore semPlazasCoches = new Semaphore(plazasParaCoches, true);
        Semaphore semParesFurgonetas = new Semaphore(PARES_FURGONETAS, true);
        Semaphore semEntrada = new Semaphore(1, true);
        Semaphore mutexPlazas = new Semaphore(1);

        System.out.printf("=== APERTURA DEL PARKING (%d plazas: %d pares furgonetas [1-%d] y %d plazas coches [%d-%d]) ===%n",
                NUM_PLAZAS, PARES_FURGONETAS, plazasReservadasFurgos,
                plazasParaCoches, plazasReservadasFurgos + 1, NUM_PLAZAS);

        for (int i = 1; i <= NUM_COCHES; i++) {
            String matricula = generarMatricula("C", i);
            new Thread(new Coche(matricula, plazas, plazasReservadasFurgos,
                    semPlazasCoches, semEntrada, mutexPlazas)).start();
        }

        for (int i = 1; i <= NUM_FURGONETAS; i++) {
            String matricula = generarMatricula("F", i);
            new Thread(new Furgoneta(matricula, plazas, plazasReservadasFurgos,
                    semParesFurgonetas, semEntrada, mutexPlazas)).start();
        }
    }

    private static String generarMatricula(String prefijo, int id) {
        String letras = "BCDFGHJKLMNPQRSTVWXYZ";
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        char l1 = letras.charAt(rnd.nextInt(letras.length()));
        char l2 = letras.charAt(rnd.nextInt(letras.length()));
        char l3 = letras.charAt(rnd.nextInt(letras.length()));
        return String.format("%s-%04d-%c%c%c", prefijo, 1000 + id, l1, l2, l3);
    }
}
