package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

public class AddApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int num1 = 0 ;
        int num2 = 0;

        System.out.println("Please provide two ints");

        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        System.out.printf("Sum: %d\n", num1 + num2);


    }
}
