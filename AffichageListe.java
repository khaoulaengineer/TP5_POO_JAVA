package tp5;

import java.util.List;

public class AffichageListe {

    public static void afficherListe(List<?> liste) {
        System.out.print("Liste : [");
        for (int i = 0; i < liste.size(); i++) {
            System.out.print(liste.get(i));
            if (i < liste.size() - 1)
                System.out.print(", ");
        }
        System.out.println("]  (taille : " + liste.size() + ")");
    }

    public static void main(String[] args) {

        System.out.println("── String ──");
        afficherListe(List.of("Java", "Python", "C#"));

        System.out.println("── Integer ──");
        afficherListe(List.of(1, 2, 3, 4, 5));

        System.out.println("── Double ──");
        afficherListe(List.of(1.1, 2.2, 3.3));

        System.out.println("── Boolean ──");
        afficherListe(List.of(true, false, true));
    }
}