package ae_arraysAssignment;

import java.util.Scanner;
import java.util.Arrays;

public class ZeroPermutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Enter length of array
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] ans = new int[n];
        ans = buildArray(arr);
        System.out.println(Arrays.toString(ans));
    }

    public static int[] buildArray(int[] nums) {
        int[] temp = new int[nums.length];
        for(int i = 0; i < nums.length; i++) {
            temp[i] = nums[nums[i]];
        }
        return temp;
    }
}