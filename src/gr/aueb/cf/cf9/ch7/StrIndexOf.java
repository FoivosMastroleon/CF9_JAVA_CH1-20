package gr.aueb.cf.cf9.ch7;

public class StrIndexOf {

    public static void main(String[] args) {

        String cf = "Coding Factory";

        int positionOfo = cf.indexOf("o");
        System.out.println(positionOfo);

        int positionOfNexto =cf.indexOf("o", 2);
        System.out.println(positionOfNexto);

        int positionOfLasto = cf.lastIndexOf("o");
        System.out.println(positionOfLasto);


    }


    public static String getExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".")+ 1);

    }
}
