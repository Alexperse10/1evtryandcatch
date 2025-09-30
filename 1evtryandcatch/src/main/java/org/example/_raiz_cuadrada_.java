package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class _raiz_cuadrada_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try{
                System.out.println("introduce un numero");
                double numero1 = sc.nextDouble();
                if (numero1<0){
                    System.out.println("error el numero debe ser positivo");
                }else {
                    double raiz = Math.sqrt(numero1);
                    System.out.println("la raiz cuadrada es: "+raiz);
                    break;
                }

            }catch (InputMismatchException e) {
                System.out.println("introduce un numero no una palabra");
                sc.nextLine();  
            }
        }
    }
}
