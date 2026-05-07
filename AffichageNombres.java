package tp5;

import java.util.List;

public class AffichageNombres {

    public static void afficherNombres(List<? extends Number> liste) {
        System.out.print("Nombres : [");
        double somme = 0;
        for (int i = 0; i < liste.size(); i++) {
            System.out.print(liste.get(i));
            if (i < liste.size() - 1)
                System.out.print(", ");
            somme += liste.get(i).doubleValue();
        }
        System.out.println("]");
        System.out.println("Somme   : " + somme);
        System.out.println("Moyenne : " + (somme / liste.size()));
    }

    public static void main(String[] args) {

        System.out.println("── List<Integer> ──");
        List<Integer> entiers = List.of(1, 2, 3, 4, 5);
        afficherNombres(entiers);

        System.out.println();

        System.out.println("── List<Double> ──");
        List<Double> doubles = List.of(1.5, 2.5, 3.0);
        afficherNombres(doubles);

        System.out.println();

        System.out.println("── List<Float> ──");
        List<Float> floats = List.of(1.1f, 2.2f, 3.3f);
        afficherNombres(floats);
    }
}