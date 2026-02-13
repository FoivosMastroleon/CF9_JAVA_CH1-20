package gr.aueb.cf.cf9.ch5;

public class AddApp {


    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = 0;

        sum = add(a , b);

        System.out.println("Sum = "+ sum);
    }

    public static int add(int num1, int num2) {
        int sum = 0;

        sum = num1 + num2;

        return sum ;
    }
}

