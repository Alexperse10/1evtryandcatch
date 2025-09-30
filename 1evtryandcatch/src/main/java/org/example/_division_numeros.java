package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class _division_numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("introduce un numero");
                int numero1 = sc.nextInt();
                System.out.println("introduce un segundo numero");
                int numero2 = sc.nextInt();
                int resultado = numero1 / numero2;
                System.out.println("resultado" +resultado);
                break;
            } catch (InputMismatchException e) {
                System.out.println("error debes introducir un numero entero");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("error: no se puede dividir entre 0 ");
            }
        }
    }
}