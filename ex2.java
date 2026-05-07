package tp5;

public class ex2 {
    public static void afficherLongueurSafe(String c) {
        if (c != null) {
            System.out.println("Longueur : " + c.length());
        } else {
            System.out.println("Chaîne nulle — longueur indéfinie.");
        }
    }
    public static void afficherLongueurTryCatch(String s) {
        try {
            System.out.println("Longueur : " + s.length());
        } catch (NullPointerException e) {
            System.out.println("Erreur : la chaîne est null.");
        }
    }
    public static void main(String[] args) {
        afficherLongueurSafe("hello word !");
        afficherLongueurSafe(null);
        afficherLongueurTryCatch("Java");
        afficherLongueurTryCatch(null);
    }
}


