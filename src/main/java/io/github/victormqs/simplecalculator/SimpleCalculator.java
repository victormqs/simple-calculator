package io.github.victormqs.simplecalculator;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro valor: ");
        double number1 = readValidNumber(sc);

        System.out.println("Digite o segundo valor: ");
        double number2 = readValidNumber(sc);

        System.out.println("Digite a operação ( + - / x ): ");
        sc.nextLine();
        String operation = sc.nextLine();

        double result = 0;

        switch (operation){
            case "+":
                result = sum(number1,number2);
                break;

            case "-":
                 result = subtract(number1, number2);
                 break;

            case "/":
                if (number2 == 0){
                    System.out.println("INDEFINIDO");
                    return;
                }
                result = divide(number1, number2);
                break;

            case "x":
                result = multiply(number1, number2);
                break;

            default:
                System.out.println("Operação inválida");
                return;
        }
        System.out.println(result);
    }


    public static double readValidNumber(Scanner sc){
        while (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.println("Digite um valor válido: ");
        }
        return sc.nextDouble();
    }


    public static double sum(double n1, double n2){
        return n1 + n2;
    }

    public static double subtract(double n1, double n2){
        return n1 - n2;
    }

    public static double multiply(double n1, double n2){
        return n1 * n2;
    }

    public static double divide(double n1, double n2){
        return n1 / n2;
    }
}
