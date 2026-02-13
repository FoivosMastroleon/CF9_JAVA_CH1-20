package gr.aueb.cf.cf9.ch19;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StrongPassword {

    public static void main(String[] args) {


        String s = "C0d1ngF@ct0ry"; //at least 8, at least one lowercase characters

        Pattern pattern = Pattern.compile("(?=.*[a-z])(?=.*[A-Z])(?=[0-9])(?=.*?[!@#$%^&*])^.{12,}");
        Matcher matcher = pattern.matcher(s);

        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
