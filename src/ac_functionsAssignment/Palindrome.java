package ac_functionsAssignment;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();
        int result = palindrome(num);

        if(num == result)
            System.out.println(num + " is a palindrome!");
        else
            System.out.println(num + " is not a palindrome.");
    }

    static int palindrome(int n) {
        int original = n;

        int result = 0;
        while(n != 0) {
            int r = n % 10;
            result = result * 10 + r;
            n /= 10;
        }

        return result;
    }
}
