package Ejercicios.parking2;

import java.lang.Runnable;
import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

class Coche implements Runnable {

    private final String matricula;
    private final String[] plazas;
    private final int inicioPlazasCoches;
    private final Semaphore semPlazasCoches;
    private final Semaphore semEntrada;
    private final Semaphore mutexPlazas;

    public Coche(String matricula, String[] plazas, int inicioPlazasCoches,
                 Semaphore semPlazasCoches, Semaphore semEntrada, Semaphore mutexPlazas) {
        this.matricula = matricula;
        this.plazas = plazas;
        this.inicioPlazasCoches = inicioPlazasCoches;
        this.semPlazasCoches = semPlazasCoches;
        this.semEntrada = semEntrada;
        this.mutexPlazas = mutexPlazas;
    }

    @Override
    public void run() {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();

        try {
            Thread.sleep(rnd.nextInt(500, 4001));

            int tiempoMaxEspera = rnd.nextInt(10000, 20001);
            System.out.printf("[Coche %s] Llega al parking (espera máx. %.1f s). Plazas coche libres: %d%n",
                    matricula, tiempoMaxEspera / 1000.0, semPlazasCoches.availablePermits());

            if (!semPlazasCoches.tryAcquire(tiempoMaxEspera, TimeUnit.MILLISECONDS)) {
                System.out.printf("[Coche %s] ABANDONA tras esperar %.1f s sin plaza.%n",
                        matricula, tiempoMaxEspera / 1000.0);
                return;
            }

            int plazaAsignada = -1;
            semEntrada.acquire();
            try {
                mutexPlazas.acquire();
                try {
                    for (int i = inicioPlazasCoches; i < plazas.length; i++) {
                        if (plazas[i] == null) {
                            plazas[i] = matricula;
                            plazaAsignada = i;
                            break;
                        }
                    }
                    System.out.printf(">> [Coche %s] ENTRA y ocupa PLAZA %d. Parking: %s%n",
                            matricula, plazaAsignada + 1, Arrays.toString(plazas));
                } finally {
                    mutexPlazas.release();
                }
            } finally {
                semEntrada.release();
            }

            Thread.sleep(rnd.nextInt(1000, 3001));

            mutexPlazas.acquire();
            try {
                plazas[plazaAsignada] = null;
                System.out.printf("<< [Coche %s] SALE de PLAZA %d.%n", matricula, plazaAsignada + 1);
            } finally {
                mutexPlazas.release();
            }
            semPlazasCoches.release();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}