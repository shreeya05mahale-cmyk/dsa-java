package ac_functionsAssignment;

import java.util.Scanner;

public class Triplet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a triplet: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        boolean result = triplet(num1, num2, num3);
        if(result)
            System.out.println("These are Pythagorean triples!");
        else
            System.out.println("These are not Pythagorean triples.");
    }

    static boolean triplet(int n1, int n2, int n3) {
        int max = n1;
        if(n2 > max)
            max = n2;
        if(n3 > max)
            max = n3;

        int sum = n1 * n1 + n2 * n2 + n3 * n3 - max * max;
        return sum == max * max;
    }
}
