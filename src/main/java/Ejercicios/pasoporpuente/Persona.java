package Ejercicios.pasoporpuente;

import java.lang.Runnable;
import java.util.Random;

class Persona implements Runnable {

    private final Puente puente;
    private final String idPersona;
    private final int peso;
    private final Sentido sentido;
    private final int tMinPaso;
    private final int tMaxPaso;

    public Persona(Puente puente, int peso, Sentido sentido, int tMinPaso, int tMaxPaso, String idPersona) {
        this.puente = puente;
        this.peso = peso;
        this.sentido = sentido;
        this.tMinPaso = tMinPaso;
        this.tMaxPaso = tMaxPaso;
        this.idPersona = idPersona;
    }

    public int getPeso() {
        return peso;
    }

    public Sentido getSentido() {
        return sentido;
    }

    @Override
    public void run() {
        synchronized (this.puente) {
            System.out.printf("- %s (%d kg, %s) quiere cruzar. Puente: %d kg, %d pers. [N->S: %d | S->N: %d]%n",
                    idPersona, peso, sentido, puente.getPeso(), puente.getTotalPersonas(),
                    puente.getPersonasNorteSur(), puente.getPersonasSurNorte());

            while (!this.puente.autorizacionPaso(this)) {
                try {
                    System.out.printf("# %s (%s) debe esperar.%n", idPersona, sentido);
                    this.puente.wait();
                } catch (InterruptedException ex) {
                    System.out.printf("Interrupción mientras %s esperaba para cruzar.%n", idPersona);
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.printf("> %s (%d kg, %s) ENTRA. Puente: %d kg, %d pers. [N->S: %d | S->N: %d]%n",
                    idPersona, peso, sentido, puente.getPeso(), puente.getTotalPersonas(),
                    puente.getPersonasNorteSur(), puente.getPersonasSurNorte());
        }

        // Cruzo el puente sin multiplicar por 1000 para acelerar la simulación.
        Random r = new Random();
        int tiempoPaso = tMinPaso + r.nextInt(tMaxPaso - tMinPaso + 1);
        try {
            Thread.sleep(tiempoPaso);
        } catch (InterruptedException ex) {
            System.out.printf("Interrupción mientras %s cruzaba el puente.%n", idPersona);
            Thread.currentThread().interrupt();
        }

        // Salgo del puente y aviso a todos los hilos que están esperando.
        synchronized (this.puente) {
            this.puente.terminaPaso(this);
            System.out.printf("< %s (%s) SALE. Puente: %d kg, %d pers. [N->S: %d | S->N: %d]%n",
                    idPersona, sentido, puente.getPeso(), puente.getTotalPersonas(),
                    puente.getPersonasNorteSur(), puente.getPersonasSurNorte());
            this.puente.notifyAll();
        }
    }
}