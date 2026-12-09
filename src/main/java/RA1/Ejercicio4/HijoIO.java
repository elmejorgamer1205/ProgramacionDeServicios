package RA1.Ejercicio4;

import java.util.Scanner;

public class HijoIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int num = sc.nextInt();
            System.out.println(num * num);
        }
    }
}