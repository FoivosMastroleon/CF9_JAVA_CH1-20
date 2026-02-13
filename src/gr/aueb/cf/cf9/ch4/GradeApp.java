package gr.aueb.cf.cf9.ch4;

import java.util.Scanner;

/** It receives a grade from the user
 * and based on the evaluation scale
 * a message appears
 */

public class GradeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int grade = 0;

        System.out.println("Please insert your grade");
        grade = scanner.nextInt();

        switch (grade) {
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("Below the base");
                break;
            case 5:
            case 6:
                System.out.println("Good");
            case 7:
            case 8:
                System.out.println("Very good");
            case 9:
            case 10:
                System.out.println("Excellent");
                break;
            default:
                System.out.println("Your grade must be between 1-10");
                break;

        }
    }
}
