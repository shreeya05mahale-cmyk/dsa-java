package ac_functionsAssignment;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = input.nextInt();
        int f = factorial(num);
        System.out.println(f);
    }

    static int factorial(int n) {
        if(n == 0)
            return 1;

        int f = 1;
        for(int i = n; i >= 1; i--) {
            f =  f * i;
        }
        return f;
    }
}
