package io.github.victormqs.simplecalculator;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double number1 = readValidNumber(sc);

        System.out.print("Digite o segundo valor: ");
        double number2 = readValidNumber(sc);

        System.out.print("Digite a operação ( + - / x ): ");
        String operation = readValidOperation(sc);

        try {
            double result = calculate(number1, number2, operation);
            System.out.println(result);
        } catch(ArithmeticException e){
            System.out.println("INDEFINIDO: " + e.getMessage());
        }
    }


    public static double calculate(double n1, double n2, String operation){
        double result = 0;
        switch (operation){
            case "+":
                result = sum(n1,n2);
                break;

            case "-":
                result = subtract(n1, n2);
                break;

            case "/":
                if (n2 == 0){
                    throw new ArithmeticException("Divisão por zero é indefinida");
                }
                result = divide(n1, n2);
                break;

            case "x", "X", "*":
                result = multiply(n1, n2);
                break;
        }
        return result;
    }


    public static String readValidOperation(Scanner sc) {
        while (true) {
            String input = sc.nextLine();

            switch (input) {
                case "+", "-", "/", "x", "X", "*":
                    return input;
                default:
                    System.out.print("Digite uma operação válida ( + - / x ): ");
            }
        }
    }



    public static double readValidNumber(Scanner sc){
        while (true){
            String input = sc.nextLine().replace(",",".");

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e){
                System.out.println("Digite um número válido: ");
            }
        }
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
