package ab_functions;

import java.util.Arrays;

public class ChangeValue {
    public static void main(String[] args) {
        int[] arr = {1, 3, 7, 34, 67};
        change(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void change(int[] a) {
        a[0] = 99;
    }
}
