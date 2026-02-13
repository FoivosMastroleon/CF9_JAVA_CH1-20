package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

public class CalculatorApp {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        final int EXIT = 6;
        int result = 0;


        while (true) {
            printMenu();
            choice = getOneInt();


            if (!isChoiceValid(choice)){
                System.out.println("The choice must be between 1-6");
                continue;
            }

            if (choice == EXIT){
                System.out.println("Exit....");
                break;
            }

            result = getResulOnChoice(choice);
            System.out.println("Result is : " + result);
    }
}   public static void printMenu() {
        System.out.println("Choose one of the following:");
        System.out.println("1. Add");
        System.out.println("2. Remove");
        System.out.println("3. Mul");
        System.out.println("4. Div");
        System.out.println("5. Mod");
        System.out.println("6. Exit");

    }

    public static int getOneInt(){
        return scanner.nextInt();


    }

    public static boolean isChoiceValid(int choice){
        return choice >= 1 && choice <= 6;
    }

    public static int getResulOnChoice(int choice) {
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Please give 2 numbers");
        num1 =getOneInt();
        num2 = getOneInt();

        return  switch (choice){
            case 1 -> add(num1,num2);
            case 2 -> sub(num1,num2);
            case 3 ->mul(num1, num2);
            case 4 ->div(num1, num2);
            case 5 -> mod(num1, num2);
            default -> 0;
        };

    }
    public static int add(int num1, int num2) {
        return num1 + num2;
    }

    public static int sub(int num1, int num2) {
        return num1 - num2;

    }

    public static int mul(int num1, int num2) {
        return num1 * num2;


    }

    public static int div(int num1, int num2){
        if (num2 ==0 ) return 0;
        return num1 / num2;

    }

    public static int mod(int num1, int num2){
        if(num2 ==0) return 0;
        return num1 % num2;
    }

    }
