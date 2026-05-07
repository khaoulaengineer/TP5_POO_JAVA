package tp5;

public class Paire<T, U> {
    private T premier;
    private U second;

    public Paire(T premier, U second) {
        this.premier = premier;
        this.second = second;
    }

    public T getPremier() { return premier; }
    public U getSecond()  { return second;  }

    public void afficherPaire() {
        System.out.println("(" + premier + ", " + second + ")");
    }

    public static void main(String[] args) {
        Paire<String, Integer> p1 = new Paire<>("Khaoula", 21);
        p1.afficherPaire();
        System.out.println("Premier : " + p1.getPremier());
        System.out.println("Second  : " + p1.getSecond());

        System.out.println("─────────────────");

        Paire<String, String> p2 = new Paire<>("Ville", "Al Hoceima");
        p2.afficherPaire();

        System.out.println("─────────────────");

        Paire<Integer, Double> p3 = new Paire<>(1, 3.14);
        p3.afficherPaire();
    }
}