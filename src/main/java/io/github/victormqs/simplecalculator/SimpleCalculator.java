package io.github.victormqs.simplecalculator;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro valor: ");
        double number1 = sc.nextDouble();
        System.out.println("Digite o segundo valor: ");
        double number2 = sc.nextDouble();
        System.out.println("Digite a operação ( + - / x ): ");
        sc.nextLine();
        String operation = sc.nextLine();

        double result = 0;

        switch (operation){
            case "+":
                result = number1 + number2;
                break;
            case "-":
                 result = number1 - number2;
                 break;
            case "/":
                result = number1 / number2;
                break;
            case "x":
                result = number1 * number2;
                break;
            default:
                System.out.println("Operação inválida");
        }

        System.out.println(result);

    }
}
