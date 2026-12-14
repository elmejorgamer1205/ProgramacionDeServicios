package Ejercicios.parking1;

import java.lang.Runnable;
import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

class Coche implements Runnable {

    private final String matricula;
    private final String[] plazas;
    private final Semaphore semPlazas;
    private final Semaphore semEntrada;
    private final Semaphore mutexPlazas;

    public Coche(String matricula, String[] plazas, Semaphore semPlazas,
                 Semaphore semEntrada, Semaphore mutexPlazas) {
        this.matricula = matricula;
        this.plazas = plazas;
        this.semPlazas = semPlazas;
        this.semEntrada = semEntrada;
        this.mutexPlazas = mutexPlazas;
    }

    @Override
    public void run() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        try {
            // 1. Circulo por la ciudad antes de llegar al centro comercial (entre 0,5 y 4 s).
            int tiempoCirculando = rnd.nextInt(500, 4001);
            System.out.printf("[Coche %s] Circulando por la ciudad...%n", matricula);
            Thread.sleep(tiempoCirculando);

            // 2. Llego al parking e intento conseguir una plaza (espero entre 10 y 20 s como máximo).
            int tiempoMaxEspera = rnd.nextInt(10000, 20001);
            System.out.printf("[Coche %s] Llega al parking (esperará máx. %.1f s). Plazas libres: %d%n",
                    matricula, tiempoMaxEspera / 1000.0, semPlazas.availablePermits());

            boolean plazaConseguida = semPlazas.tryAcquire(tiempoMaxEspera, TimeUnit.MILLISECONDS);

            if (!plazaConseguida) {
                System.out.printf("[Coche %s] ABANDONA el parking tras esperar %.1f s sin plaza libre.%n",
                        matricula, tiempoMaxEspera / 1000.0);
                return;
            }

            // 3. Cruzo la entrada y ocupo la primera plaza libre del array.
            int plazaAsignada = -1;
            semEntrada.acquire();
            try {
                mutexPlazas.acquire();
                try {
                    for (int i = 0; i < plazas.length; i++) {
                        if (plazas[i] == null) {
                            plazas[i] = matricula;
                            plazaAsignada = i;
                            break;
                        }
                    }
                    System.out.printf(">> [Coche %s] ENTRA por la barrera y aparca en PLAZA %d. Estado: %s%n",
                            matricula, plazaAsignada + 1, Arrays.toString(plazas));
                } finally {
                    mutexPlazas.release();
                }
            } finally {
                semEntrada.release();
            }

            // 4. Me quedo estacionado entre 1 y 3 segundos.
            int tiempoEstacionado = rnd.nextInt(1000, 3001);
            Thread.sleep(tiempoEstacionado);

            // 5. Libero mi plaza en el array y devuelvo el permiso al semáforo.
            mutexPlazas.acquire();
            try {
                plazas[plazaAsignada] = null;
                System.out.printf("<< [Coche %s] SALE de la PLAZA %d tras %.1f s.%n",
                        matricula, plazaAsignada + 1, tiempoEstacionado / 1000.0);
            } finally {
                mutexPlazas.release();
            }
            semPlazas.release();

        } catch (InterruptedException e) {
            System.err.printf("[Coche %s] Hilo interrumpido.%n", matricula);
            Thread.currentThread().interrupt();
        }
    }
}
