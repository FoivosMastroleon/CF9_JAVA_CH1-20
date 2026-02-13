package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/** Ο χρήστης εισάγει 2 τιμές, αριθμητή και παρονομαστή
 *και το πρόγραμμα υπολογίζει το πηλικο, επαναληπτικά.
 *
 * Αν ο αριθμητής είναι 0 τότε το πρόγραμμα διακόπτεται.
 * Αν ο παρονομαστής είναι 0, τότε η διαδικασία επαναλαμβάνεται
 *
 */

public class DivisionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numerator = 0;
        int denominator = 0;
        int result = 0;

        while (true){
            System.out.println("Παρακαλώ εισάγετε τον αριθμητή: ");
            numerator = scanner.nextInt();

            if (numerator == 0 ){
                System.out.println("Ο αριθμητής είναι 0. Έξοδος....");
                break;
            }

            System.out.println("Παρακαλώ εισάγετε τον παρονομαστή");
            denominator = scanner.nextInt();

            if (denominator == 0) {
                System.out.println("Δεν μπορείτε να διαιρέσετε με το 0");
                continue;
            }

            result = numerator / denominator;
            System.out.println("Το αποτέλεσμα είναι :  "+ result);
        }



    }
}
