package Ejercicios.pasoporpuente;

import java.util.Random;

public class PasoPorPuenteAmbosSentidos {

    public static void main(String[] args) {
        final Puente puente = new Puente();

        int tMinLlegada = 1;
        int tMaxLlegada = 30;
        int tMinPaso = 10;
        int tMaxPaso = 50;
        int minPeso = 40;
        int maxPeso = 120;

        System.out.println(">>>>>>>>>>>> Comienza simulación de puente en ambos sentidos.");
        Random r = new Random();
        int idPersona = 1;

        while (true) {
            int tLlegada = tMinLlegada + r.nextInt(tMaxLlegada - tMinLlegada + 1);
            int pesoPersona = minPeso + r.nextInt(maxPeso - minPeso + 1);
            Sentido sentido = r.nextBoolean() ? Sentido.NORTE_SUR : Sentido.SUR_NORTE;

            try {
                Thread.sleep(tLlegada);
            } catch (InterruptedException ex) {
                System.out.println("Interrumpido proceso principal.");
                Thread.currentThread().interrupt();
                break;
            }

            Thread hiloPersona = new Thread(
                    new Persona(puente, pesoPersona, sentido, tMinPaso, tMaxPaso, "P" + idPersona));
            hiloPersona.start();
            idPersona++;
        }
    }
}
