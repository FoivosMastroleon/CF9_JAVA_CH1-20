package gr.aueb.cf.cf9.ch4;

import java.util.Scanner;

public class EvenOddApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        boolean isEven = false;

        System.out.println("give a number");
        num = scanner.nextInt();

    }

    public static boolean isEven(int num) {
        return num % 2 ==0;
    }

    public static boolean isOdd (int num) {
        return num % 2 !=0;

    }
}

