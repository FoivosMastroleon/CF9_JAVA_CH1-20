package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/** δικαίωμα ψήφου σε ηλικίες > 18.
 * Ελέγχει αν μια ηλικία έχει δικαίωμα να ψηφίσει
 */

public class VoteEligible {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = 0;
        boolean isEligible = false;
        final int VOTING_AGE = 18;

        System.out.println(" Παρακαλω πείτε μας την ηλικία σας");

        age = scanner.nextInt();

        isEligible = age >= VOTING_AGE;

        System.out.println("You are eligible to vote: " + isEligible);
    }
}
