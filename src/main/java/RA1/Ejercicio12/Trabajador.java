package RA1.Ejercicio12;

public class Trabajador {
    public static void main(String[] args) {
        long inicio = Long.parseLong(args[0]);
        long fin = Long.parseLong(args[1]);
        long pares = 0, impares = 0, suma = 0;
        for (long i = inicio; i <= fin; i++) {
            if (i % 2 == 0) pares++;
            else impares++;
            suma += i;
        }
        System.out.println(pares + "," + impares + "," + suma);
    }
}