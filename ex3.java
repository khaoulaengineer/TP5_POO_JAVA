package tp5;


import java.util.Scanner;


public class ex3 {

    public static void accesAvecIf(int[] tab, int indx) {
        if (indx >= 0 && indx < tab.length) {
            System.out.println("Valeur : " + tab[indx]);
        } else {
            System.out.println("Index invalide (0 à " + (tab.length - 1) + ").");
        }
    }
    public static void accesAvecTryCatch(int[] tab, int indx) {
        try {
            System.out.println("Valeur : " + tab[indx]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : index hors limites.");
        }
    }


    public static void main(String[] args) {
        int[] tableau = {10, 20, 30, 40, 50};
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un index : ");
        int idx = Integer.parseInt(sc.nextLine());
        accesAvecIf(tableau, idx);
        accesAvecTryCatch(tableau, idx);
    }
}



