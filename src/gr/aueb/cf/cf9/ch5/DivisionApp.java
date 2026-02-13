package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

public class DivisionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1 = 0.0;
        double num2 = 0.0;
        double result = 0.0;
        double remaining = 0.0;

        System.out.println("Please enter two numbers (doubles): ");
        num1 = scanner.nextDouble();
        num2 = scanner.nextDouble();

        result = num1 / num2;
        remaining = num1 % num2;

        System.out.printf("Result is: %.3f", result);
        System.out.println("The remaining is: "+ remaining);
    }
}
