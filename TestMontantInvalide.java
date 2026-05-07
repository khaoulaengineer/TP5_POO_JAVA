package tp5;
class MontantInvalideException extends Exception {
    public MontantInvalideException(double montant) {
        super("Montant invalide : " + montant + " (doit être > 0)");
    }
}
    public class TestMontantInvalide {
        public static void tester(double montant) throws MontantInvalideException {
            if (montant <= 0)
                throw new MontantInvalideException(montant);
            System.out.println("Montant valide : " + montant);
        }

        public static void main(String[] args) {
            try {
                tester(150.0);
                tester(-50.0);
            } catch (MontantInvalideException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
            try {
                tester(0);
            } catch (MontantInvalideException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

