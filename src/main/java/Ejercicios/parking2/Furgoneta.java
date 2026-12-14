package Ejercicios.parking2;

import java.lang.Runnable;
import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

class Furgoneta implements Runnable {

    private final String matricula;
    private final String[] plazas;
    private final int limitePlazasFurgos;
    private final Semaphore semParesFurgonetas;
    private final Semaphore semEntrada;
    private final Semaphore mutexPlazas;

    public Furgoneta(String matricula, String[] plazas, int limitePlazasFurgos,
                     Semaphore semParesFurgonetas, Semaphore semEntrada, Semaphore mutexPlazas) {
        this.matricula = matricula;
        this.plazas = plazas;
        this.limitePlazasFurgos = limitePlazasFurgos;
        this.semParesFurgonetas = semParesFurgonetas;
        this.semEntrada = semEntrada;
        this.mutexPlazas = mutexPlazas;
    }

    @Override
    public void run() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        try {
            Thread.sleep(rnd.nextInt(500, 4001));

            int tiempoMaxEspera = rnd.nextInt(10000, 20001);
            System.out.printf("[Furgoneta %s] Llega al parking (espera máx. %.1f s). Pares (impar,par) libres: %d%n",
                    matricula, tiempoMaxEspera / 1000.0, semParesFurgonetas.availablePermits());

            if (!semParesFurgonetas.tryAcquire(tiempoMaxEspera, TimeUnit.MILLISECONDS)) {
                System.out.printf("[Furgoneta %s] ABANDONA tras esperar %.1f s sin par de plazas libre.%n",
                        matricula, tiempoMaxEspera / 1000.0);
                return;
            }

            // Busco un par (índice par -> plaza impar, índice impar -> plaza par).
            int indiceImpar = -1;
            semEntrada.acquire();
            try {
                mutexPlazas.acquire();
                try {
                    for (int i = 0; i < limitePlazasFurgos; i += 2) {
                        if (plazas[i] == null && plazas[i + 1] == null) {
                            plazas[i] = matricula;
                            plazas[i + 1] = matricula;
                            indiceImpar = i;
                            break;
                        }
                    }
                    System.out.printf(">> [Furgoneta %s] ENTRA y ocupa PLAZAS (%d, %d). Parking: %s%n",
                            matricula, indiceImpar + 1, indiceImpar + 2, Arrays.toString(plazas));
                } finally {
                    mutexPlazas.release();
                }
            } finally {
                semEntrada.release();
            }

            Thread.sleep(rnd.nextInt(1000, 3001));

            mutexPlazas.acquire();
            try {
                plazas[indiceImpar] = null;
                plazas[indiceImpar + 1] = null;
                System.out.printf("<< [Furgoneta %s] SALE y libera PLAZAS (%d, %d).%n",
                        matricula, indiceImpar + 1, indiceImpar + 2);
            } finally {
                mutexPlazas.release();
            }
            semParesFurgonetas.release();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}