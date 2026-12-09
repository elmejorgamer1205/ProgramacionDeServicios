package RA1.Ejercicio10;

public class BuscadorPrimos {
    public static void main(String[] args) {
        int inicio = Integer.parseInt(args[0]);
        int fin = Integer.parseInt(args[1]);
        int contador = 0;
        for (int i = inicio; i <= fin; i++) {
            if (esPrimo(i)) contador++;
        }
        System.out.println(contador);
    }

    private static boolean esPrimo(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}