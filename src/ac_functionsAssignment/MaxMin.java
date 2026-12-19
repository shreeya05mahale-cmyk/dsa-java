package ac_functionsAssignment;

import java.util.Scanner;

public class MaxMin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        find(num1, num2, num3);
    }

    static void find(int n1, int n2, int n3) {
        int max = n1;
        if(n2 > max) {
            max = n2;
        }
        if(n3 > max) {
            max = n3;
        }
        System.out.println("Max is " + max);

        int min = n1;
        if (n2 < min)
            min = n2;
        if (n3 < min)
            min = n3;
        System.out.println("Min is " + min);
    }
}
