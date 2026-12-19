package ab_functions;

public class Overloading {
    public static void main(String[] args) {
        fun(67);
        fun();
        fun(45, 34);
    }

    static void fun(int a) {
        System.out.println(a);
    }

    static void fun(){
        System.out.println("Hello");
    }

    static void fun(int a, int b) {
        System.out.println(a + b);
    }
}
