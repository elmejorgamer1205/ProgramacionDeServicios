package RA1.Ejercicio3;

public class Hijo {
    public static void main(String[] args) {
        if (args.length > 0) {
            int num = Integer.parseInt(args[0]);
            System.exit(num * num);
        }
    }
}