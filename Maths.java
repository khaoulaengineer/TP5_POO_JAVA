package tp5;

public class Maths {

    public static <T extends Number> double somme(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static void main(String[] args) {

        System.out.println("── Integer ──");
        System.out.println("3 + 4         = " + somme(3, 4));
        System.out.println("10 + 20       = " + somme(10, 20));

        System.out.println("\n── Double ──");
        System.out.println("1.5 + 2.5     = " + somme(1.5, 2.5));
        System.out.println("3.14 + 1.86   = " + somme(3.14, 1.86));

        System.out.println("\n── Float ──");
        System.out.println("1.1f + 2.2f   = " + somme(1.1f, 2.2f));

        System.out.println("\n── Long ──");
        System.out.println("100L + 200L   = " + somme(100L, 200L));
    }
}