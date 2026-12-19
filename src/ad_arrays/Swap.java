package ad_arrays;

import java.util.Arrays;

public class Swap {
    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 7};
        swap(arr, 1, 3);

        //System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;

        System.out.println(Arrays.toString(a));
    }
}
