package ac_functionsAssignment;

import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter number: ");
        int num = input.nextInt();

        boolean result = find(num);
        if(result)
            System.out.println(num + " is even.");
        else
            System.out.println(num + " is odd.");
    }

    static boolean find(int n) {
        if (n % 2 == 0)
            return true;
        else
            return false;
    }
}
