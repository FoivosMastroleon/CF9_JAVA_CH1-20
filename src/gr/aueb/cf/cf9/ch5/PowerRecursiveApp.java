package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

public class PowerRecursiveApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int inputPower = 0;
        int inputBase = 0;

        int result = pow(inputPower,inputBase);

        System.out.println("RESULT = " + result);
    }

    public static int pow(int base, int power) {
        if (power == 0){
            return 1;
        }

        return base* pow(base, power-1);


    }
}
