
package tp5;

import java.util.Arrays;

public class UtilTableau {

    public static <T> void afficherTableau(T[] tableau) {
        System.out.print("Tableau : [");
        for (int i = 0; i < tableau.length; i++) {
            System.out.print(tableau[i]);
            if (i < tableau.length - 1)
                System.out.print(", ");
        }
        System.out.println("]");
    }
    public static <T> T getPremier(T[] tableau) {
        if (tableau == null || tableau.length == 0)
            throw new IllegalArgumentException("Tableau vide ou null !");
        return tableau[0];
    }

    public static void main(String[] args) {

        // Test avec String
        String[] mots = {"Java", "Python", "C#", "Kotlin"};
        afficherTableau(mots);
        System.out.println("Premier : " + getPremier(mots));

        System.out.println("─────────────────────");

        // Test avec Integer
        Integer[] nombres = {100, 200, 300, 400, 500};
        afficherTableau(nombres);
        System.out.println("Premier : " + getPremier(nombres));

        System.out.println("─────────────────────");

        // Test avec Double
        Double[] decimaux = {1.1, 2.2, 3.3};
        afficherTableau(decimaux);
        System.out.println("Premier : " + getPremier(decimaux));

        System.out.println("─────────────────────");

        try {
            String[] vide = {};
            getPremier(vide);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}