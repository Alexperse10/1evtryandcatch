package org.example;

import java.util.Scanner;

public class _conversion_cadena_numero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("introduzca un numero");
                String entrada = sc.nextLine();
                int numero1 = Integer.parseInt(entrada);
                System.out.println("has escrito el numero " + numero1);
                break;
            } catch (NumberFormatException e) {
                System.out.println("no es un numero valido");
            }
        }
    }

}