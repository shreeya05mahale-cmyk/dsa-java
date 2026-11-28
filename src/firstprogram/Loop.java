package firstprogram;

import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
//        int count = 1;
//        while(count != 5) {
//            System.out.println(count);
//            count++;
//        }
//
//        for(int i = 1; i != 5; i++) {
//            System.out.println(i);
//        }

//        int a = -1;
//        int b = 1;
//        Scanner in = new Scanner(System.in);
//
//        int n = in.nextInt();
//        int i = 0;
//        while(i != n) {
//            int temp = b;
//            b = b + a;
//            a = temp;
//            System.out.print(b + " ");
//            i++;
//        }

        //Reverse a number
        int n = 6789;
        int res = 0;
        while(n != 0) {
            int x = n % 10;
            res = 10 * res + x;
            n = n / 10;
        }
        System.out.println(res);
    }
}
