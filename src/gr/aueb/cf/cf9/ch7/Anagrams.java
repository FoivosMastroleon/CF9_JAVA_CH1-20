package gr.aueb.cf.cf9.ch7;

public class Anagrams {

    public static void main(String[] args) {

        String str1 = "";

    }

    public static boolean isAnagram(String str1, String str2) {
        if (str1.length() != str2.length())
            return false;

        int[] frequency = new int[256];

        for (char c : str1.toCharArray()){
            frequency[c]++;
        }
        return  true;

    }
}
