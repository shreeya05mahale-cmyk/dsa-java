package ab_functions;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Q: Take an input of two numbers and print the sum
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();

        int sum = a + b;
        System.out.println("Sum = " + sum);
    }
}
