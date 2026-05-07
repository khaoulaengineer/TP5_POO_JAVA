package tp5;
import java.util.Scanner;
public class ex4 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Entrez un nombre entier : ");
            String saisie = sc.nextLine();
            try {
                int nmbre = Integer.parseInt(saisie);
                System.out.println("Entier converti avec succès : " + nmbre);
            } catch (NumberFormatException e) {
                System.out.println("Erreur : \"" + saisie + "\" n'est pas un entier valide.");
            }
        }
    }



