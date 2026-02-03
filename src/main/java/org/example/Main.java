package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner mv = new Scanner(System.in);
        int opcion;
        double primero,segundo,resultado;
        System.out.printf("\n--- CALCULADORA ---\n");
        System.out.println("\nIngrese el primer numero");
        primero = mv.nextDouble();
        System.out.println("\nIngrese el segundo numero");
        segundo = mv.nextDouble();
        System.out.println("\n--- ESCOJA UNA OPCION ---");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        opcion = mv.nextInt();
        switch (opcion){
            case 1:
                resultado = primero+segundo;
                System.out.println("El resultado es: "+resultado);
            break;
            case 2:
                resultado = primero-segundo;
                System.out.println("El resultado es: "+resultado);
            break;
            case 3:
                resultado = primero*segundo;
                System.out.println("El resultado es: "+resultado);
            break;
            case 4:
                if (segundo==0){
                    System.out.println("No se puede dividir por cero");
                }
                else {
                    resultado = primero / segundo;
                }
                break;
                default:
                    System.out.println("Opcion incorrecta");
        }
    }
}