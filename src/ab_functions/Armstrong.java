package ab_functions;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        System.out.println(isArmstrong(n));
    }

    static boolean isArmstrong(int num) {
        int x = num;

        int digits = 0;
        while(num > 0) {
            int r = num % 10;
            num /= 10;
            digits++;
        }

        num = x;
        int sum = 0;
        while(num > 0) {
            int r = num % 10;
            sum += (int) Math.pow(r, digits);
            num /= 10;
        }

        return x == sum;
    }
}
