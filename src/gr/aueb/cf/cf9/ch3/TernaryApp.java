package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Τριαδικός τελεστής demo.Υπολογίζει τον μικρότερο μεταξύ δυο
 * ακεραίων που δίνει ο χρήστης.
 */

public class TernaryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num1 = 0;
        int num2 = 0;
        int min = 0;
        int max = 0;

        System.out.println("Παρακαλώ δώστε 2 ακεραίους");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        if (num1 < num2) {
            min = num1;
        } else {
            min = num2;
        }
        //Conditional assignment

//        min = num1 < num2 ? num1 : num2;          // syntactic sugar

        System.out.println("Ο μικρότερος αριθμός είναι: " + min);
    }
}
