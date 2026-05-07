package tp5;

class SoldeInsuffisantException extends Exception {
    public SoldeInsuffisantException(double solde, double montant) {
        super("Solde insuffisant car votre  solde actuel  est " + solde + ", demandé=" + montant);
    }
}


public class CompteBancaire {
    private String code;
    private double solde;
    public CompteBancaire(String code, double solde) {
        this.code = code; this.solde = solde;
    }


    public void retirer(double montant) throws SoldeInsuffisantException {
        if (montant > solde)
            throw new SoldeInsuffisantException(solde, montant);
        solde -= montant;
        System.out.println("Retrait de " + montant + " effectué. Solde : " + solde);
    }


    public void verser(double montant) {
        solde += montant;
        System.out.println("Versement de " + montant + ". Solde : " + solde);
    }


    public static void main(String[] args) {
        CompteBancaire compte = new CompteBancaire("C001", 500);
        try {
            compte.retirer(7000);
            compte.retirer(50);
        } catch (SoldeInsuffisantException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}



