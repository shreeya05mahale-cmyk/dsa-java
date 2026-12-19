package ab_functions;

//Shadowing is a practice of using two variables with the same name within the scope that overlaps
public class Shadowing {
    static int x = 90; //This will be shadowed at line 9

    public static void main(String[] args) {
        System.out.println(x);
        int x = 40; //Lower level is overriding higher level (local scope)
        System.out.println(x);
        fun();
    }

    static void fun() {
        System.out.println(x); //x = 40 is not in the scope, but x = 90 is
    }
}


