package ab_functions;

import java.util.Scanner;

public class AllArmstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //int n = input.nextInt();
        for(int i = 1; i < 10000; i++) {
            if(isArmstrong(i))
                System.out.print(i + " ");
        }
    }

    static boolean isArmstrong(int num) {
        int x = num;

        int digits = 0;
        while(num > 0) {
            int r = num % 10;
            num /= 10;
            digits++;
        }

        int sum = 0;
        num = x;
        while(num > 0) {
            int r = num % 10;
            num /= 10;
            sum += (int) Math.pow(r, digits);
        }

        return x == sum;
    }
}
