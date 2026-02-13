package gr.aueb.cf.cf9.ch7;

public class StrCopyAndSubstring {

    public static void main(String[] args) {

        String str1 = "Coding";
        String str2 = str1;

        str2 = "Factory";

        System.out.println(str1);
        System.out.println(str2);

        String str3 = str1.substring(1);
        String str4 = str1.substring(1,3);


    }

    //Traverse with substring

    public static void traverse(String str) {
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.substring(i, i + 1) + " ");
        }

    }
}
