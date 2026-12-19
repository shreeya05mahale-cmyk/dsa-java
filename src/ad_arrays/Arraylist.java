package ad_arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist {
    public static void main(String[] args) {
          ArrayList<Integer> list = new ArrayList<>();
          Scanner in = new Scanner(System.in);
//        list.add(45);
//        list.add(34);
//        list.add(67);
//        System.out.println(list);
//        System.out.println(list.contains(36));
//        list.set(0, 99);
//        list.remove(2);
//        System.out.println(list);

        for(int i = 0; i < 5; i++) {
            list.add(in.nextInt());
        }
        for(int i = 0; i < 5; i++) {
            System.out.println(list.get(i));
        }
    }
}
