package ab_functions;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        //sum();
//        int x = sum2();
//        System.out.println("Sum = " + x);

        int sum = sum3(10,20);
        System.out.println(sum);
    }

    static int sum3(int x, int y) {
        int sum = x + y;
        return sum;
    }

    static int sum2() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();

        int sum = a + b;
        return sum;
    }

    static void sum() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();

        int sum = a + b;
        System.out.println("Sum = " + sum);
    }
}
