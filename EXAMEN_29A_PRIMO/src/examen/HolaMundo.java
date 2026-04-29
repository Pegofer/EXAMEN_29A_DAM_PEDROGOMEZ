package examen;

import java.util.Scanner;

public class HolaMundo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Buenos días Ceinmark, soy Marta Gómez");
        System.out.print("Introduce un número para averiguar si es primo o no: ");
        int n = sc.nextInt();

        int divisores = 0;

        System.out.print("Los divisores del número son: ");

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                divisores++;
            }
        }

        System.out.println();

        if (divisores == 2) {
            System.out.println("El número es primo");
        } else {
            System.out.println("El número no es primo");
        }

        sc.close();
    }
}