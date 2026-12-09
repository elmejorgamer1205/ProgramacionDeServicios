package RA1.Ejercicio8;

public class Calculadora {
    public static void main(String[] args) {
        if (args.length > 0) {
            int numero = Integer.parseInt(args[0]);
            int cuadrado = numero * numero;
            System.out.println("El cuadrado de " + numero + " es " + cuadrado);
        }
    }
}