package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

public class NumberFormatException {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        String inputStr = " ";

        System.out.println("Please enter a number");
//        inputStr = scanner.nextLine();
        while (!isInteger(inputStr = scanner.nextLine())) {
            System.out.println("No adequate characters ");


        }

        num = Integer.parseInt(inputStr);
        System.out.println("The number is " + num);

    }

    public static boolean isInteger(String s) {
        return s.matches("-?[0-9]+");

    }
}
