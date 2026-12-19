package ab_functions;

public class BlockScope {
    public static void main(String[] args) {
        String name = "Shreeya";
        System.out.println(name);

        {
            name = "Aditi";
            System.out.println(name);
        }

        System.out.println(name);
    }
}
