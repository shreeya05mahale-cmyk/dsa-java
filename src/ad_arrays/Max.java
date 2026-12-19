package ad_arrays;

public class Max {
    public static void main(String[] args) {
        int[] arr = {2, 57, 5, 79};
        System.out.println(max(arr));
    }

    static int max(int[] a) {
        int maxVal = a[0];

        for(int i = 1; i < a.length; i++) {
            if(a[i] > maxVal)
                maxVal = a[i];
        }
        return maxVal;
    }
}
