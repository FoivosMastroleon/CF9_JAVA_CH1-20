package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/** Ο χρήστης δίνει την ηλικία του (έστω ακέραιος)
 * και το πρόγραμμα επιστρέφει την ηλικία σε ημέρες, όπου
 * θεωρούμε οτι 1 έτος =365 ημέρες Για παράδειγμα αν δοθεί ηλικία
 * 20 ετών το αποτέλεσμα είναι 7300 ημέρες
 */

public class YearsToDays {

    public static void main(String[] args) {
        final int DAYS_IN_YEAR = 365;
        Scanner scanner = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;

        System.out.println("Παρακαλώ εισάγετε την ηλικία σας");
        inputAgeInYears = scanner.nextInt();
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        System.out.printf("Ηλικία σε έτη: %d, Ηλικία σε ημέρες %d" , inputAgeInYears, ageInDays);

    }
}
