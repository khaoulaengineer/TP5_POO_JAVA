package tp5;

public class Propagation {
    public static void C() {
        throw new RuntimeException("Exception lancée dans C");
    }
    public static void B() {
        C();
    }
    public static void A() {
        try {
            B();
        } catch (RuntimeException e) {
            System.out.println("A a capturé l'exception : " + e.getMessage());
        }
    }
public static void main(String[] args) {
        A();
    }
}


