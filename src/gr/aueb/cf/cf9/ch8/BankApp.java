package gr.aueb.cf.cf9.ch8;

import java.time.LocalDateTime;

public class BankApp {

    static double balance = 0.0;

    public static void main(String[] args) {

       int deposit =1000;

    }

    public static void deposit(double amount) throws Exception {

        try {
            if (amount < 0) throw new Exception("Amount cannot be negative");
        } catch (Exception e) {
            System.err.println(LocalDateTime.now() + " \n" + e.getMessage());
            throw e;
        }


    }



}
