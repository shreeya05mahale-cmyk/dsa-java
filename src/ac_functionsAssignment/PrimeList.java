package ac_functionsAssignment;

import java.util.Scanner;

public class PrimeList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();

        primes(num1, num2);
    }

    static void primes(int n1, int n2) {
        for(int i = n1; i <= n2; i++) {
            if(i == 1) {
                continue;
            }
            int isPrime = 0;
            for(int j = 2; j * j <= i; j++) {
                if(i % j == 0) {
                    isPrime = 1;
                    break;
                }
            }
            if(isPrime == 0)
                System.out.print(i + " ");
        }
    }
}
