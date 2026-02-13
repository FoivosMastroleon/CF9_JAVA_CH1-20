package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

public class InputException {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num1 = 0;

        System.out.println("please enter one int");
        num1 = scanner.nextInt();

        while (!scanner.hasNextInt()) {
            System.out.println("Not adequate characters");
            scanner.nextLine();
        }

        num1 = scanner.nextInt();

        System.out.println("Num: " + num1);


    }




}
