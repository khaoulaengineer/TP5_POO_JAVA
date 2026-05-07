package tp5;

class SoldeInsufException extends Exception {
    public SoldeInsufException(double solde, double montant) {
        super("Solde insuffisant : solde=" + solde + ", demandé=" + montant);
    }
}

class MtantInvalideException extends Exception {
    public MtantInvalideException(double montant) {
        super("Montant invalide : " + montant + " (doit être > 0)");
    }
}

public class CpteBancaire {
    private String code;
    private double solde;

    public CpteBancaire(String code, double solde) {
        this.code = code;
        this.solde = solde;
    }

    public void retirer(double montant)
            throws MtantInvalideException, SoldeInsufException {
        if (montant <= 0)
            throw new MtantInvalideException(montant);
        if (montant > solde)
            throw new SoldeInsufException(solde, montant);
        solde -= montant;
        System.out.println("Retrait de " + montant + " effectué. Solde : " + solde);
    }

    public void verser(double montant) {
        solde += montant;
        System.out.println("Versement de " + montant + ". Solde : " + solde);
    }

    public static void main(String[] args) {
        CpteBancaire compte = new CpteBancaire("C001", 1000);

        try {
            compte.retirer(900);
        } catch (MtantInvalideException | SoldeInsufException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            compte.retirer(-50);
        } catch (MtantInvalideException | SoldeInsufException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            compte.retirer(400);
        } catch (MtantInvalideException | SoldeInsufException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}