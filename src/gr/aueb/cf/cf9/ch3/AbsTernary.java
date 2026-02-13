package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/** Calculates the absolute
 * of a number by using ternary.
 * Absolute of a number  is always positive.
 * E.g. Tha absolute of -5 = 5 and the
 * absolute of 5 = 5
 */


public class AbsTernary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int abs = 0;

        System.out.println("Please give a number");
        num = scanner.nextInt();

        if (num >= 0) {
            abs = num;
        } else {
            abs = -num;
        }

    }
}
