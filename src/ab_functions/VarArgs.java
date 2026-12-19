package ab_functions;

import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun(45, 23, 56, 77, 23);
        //mutiple(3, 4, "Shreeya", "Eren", "Lelouch");
    }

    static void fun(int ...v) {
        System.out.println(Arrays.toString(v));
    }

    static void multiple(int a, int b, String ...v) {
    }
}
