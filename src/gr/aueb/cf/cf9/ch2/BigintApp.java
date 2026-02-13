package gr.aueb.cf.cf9.ch2;


import java.math.BigInteger;
import java.text.NumberFormat;
import java.util.Locale;

public class BigintApp {

    public static void main(String[] args) {
        BigInteger bigNum1 = new BigInteger("123456789");
        BigInteger bigNum2 = new BigInteger("987654321");
        BigInteger bigResult;

        bigResult = bigNum1.add(bigNum2);

        System.out.printf("The result is: %,d%n", bigResult);

        NumberFormat nf = NumberFormat.getInstance(Locale.US);
        System.out.println("Result: " + nf.format(bigResult));
    }
}
