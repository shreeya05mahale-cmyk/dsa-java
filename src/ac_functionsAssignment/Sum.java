package ac_functionsAssignment;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        int x = sum(num);
        System.out.println("Sum of first " + num + " numbers is " + x);
    }

    static int sum(int n) {
        int x = 0;
        for(int i = 1; i <= n; i++) {
            x += i;
        }
        return x;
    }
}
