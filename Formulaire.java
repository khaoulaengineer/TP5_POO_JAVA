package tp5;

class ChampObligatoireException extends Exception {
    public ChampObligatoireException(String champ) {
        super("Le champ \"" + champ + "\" est obligatoire.");
    }
}

public class Formulaire {

    public static void validerFormulaire(String nom, String email)
            throws ChampObligatoireException {
        if (nom == null || nom.trim().isEmpty())
            throw new ChampObligatoireException("nom");
        if (email == null || email.trim().isEmpty())
            throw new ChampObligatoireException("email");
        System.out.println("Formulaire valide : nom=" + nom + ", email=" + email);
    }

    public static void main(String[] args) {
        try {
            validerFormulaire("Khaoula", "khaoula@ensah.ma");
        } catch (ChampObligatoireException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            validerFormulaire("", "khaoula@ensah.ma");
        } catch (ChampObligatoireException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            validerFormulaire("Khaoula", null);
        } catch (ChampObligatoireException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            validerFormulaire("", "");
        } catch (ChampObligatoireException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}