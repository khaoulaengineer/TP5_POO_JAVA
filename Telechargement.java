package tp5;

class QuotaDepasseException extends Exception {
    public QuotaDepasseException(double taille, double limite) {
        super("Quota dépassé : " + taille + " Mo > limite " + limite + " Mo");
    }
}

public class Telechargement {
    private static final double LIMITE = 100.0;

    public static void telechargerFichier(double taille) throws QuotaDepasseException {
        if (taille > LIMITE)
            throw new QuotaDepasseException(taille, LIMITE);
        System.out.println("Téléchargement de " + taille + " Mo lancé avec succès.");
    }

    public static void main(String[] args) {

        try {
            telechargerFichier(50.0);
        } catch (QuotaDepasseException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


        try {
            telechargerFichier(150.0);
        } catch (QuotaDepasseException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            telechargerFichier(100.0);
        } catch (QuotaDepasseException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
