package gr.aueb.cf.cf9.ch6;

import java.util.Arrays;

public class DeepArrayCopy {

    public static void main(String[] args) {


        int[] arr = {5, 2, 9, 4, 1};
        int[] arrCopy;

        arrCopy = getArrayDeepCopy(arr);

        arrCopy[0] = 1000;
        System.out.println(arr[0]);

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));


    }

    public static int[] getArrayDeepCopy(int[] arr) {
        int[] destinationArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }
}
