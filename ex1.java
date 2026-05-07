package tp5;
import java.util.Scanner;


public class ex1 {

    public static double calcul(int num1, int num2) {

        if (num2 == 0) {
            throw new ArithmeticException("Division by zero");
        } else {
            double resultat = (double) num1 / num2;
            return resultat;
        }
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Entrez le dividende : ");
            int num1 = scanner.nextInt();

            System.out.print("Entrez le diviseur : ");
            int num2 = scanner.nextInt();
            double resultat = ex1.calcul(num1, num2);

            System.out.println("Résultat : " + num1 + " / " + num2 + " = " + resultat);


        } catch (ArithmeticException e) {

            System.out.println(e.getMessage());
        }

    }

}
