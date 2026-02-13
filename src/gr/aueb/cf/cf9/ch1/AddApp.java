package gr.aueb.cf.cf9.ch1;

/**
 * Προσθέτει δυο ακεραιους και εμφασνιζει
 * το αποτελεσμα στην κονσόλα
 */
public class AddApp {

    public static void main(String[] args){

        //Δηλωση και αρχικοποίση μεταβλητών
        int num1 = 500_000 ;
        int num2 = 10_000;
        int result = 0;

        //Εντολές
        result = num1 + num2;

        //Εκτύπωση αποτελέσματος
        System.out.println("Το αποτέλεσμα είναι: " + result);
        System.out.println("Το άθροισμα των:"  +num1 + " , " + num2 + " είναι: " +result);
        System.out.printf("Το άθροισμα των %,d, %d είναι: %,d\n", num1, num2, result);
    }


}
