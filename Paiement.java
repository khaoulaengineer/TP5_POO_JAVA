package tp5;

class PaiementRefuseException extends Exception {
    public PaiementRefuseException(double montant, double plafond) {
        super("Paiement refusé : " + montant + " € dépasse le plafond de " + plafond + " €");
    }
}

class CarteExpireeException extends Exception {
    public CarteExpireeException() {
        super("Carte expirée.");
    }
}

public class Paiement {
    private static final double PLAFOND = 1000.0;
    private boolean carteExpiree;

    public Paiement(boolean carteExpiree) {
        this.carteExpiree = carteExpiree;
    }

    public void payer(double montant)
            throws PaiementRefuseException, CarteExpireeException {
        if (carteExpiree)
            throw new CarteExpireeException();
        if (montant > PLAFOND)
            throw new PaiementRefuseException(montant, PLAFOND);
        System.out.println("Paiement de " + montant + " € accepté.");
    }

    public static void main(String[] args) {
        Paiement p1 = new Paiement(false);
        try {
            p1.payer(500.0);
        } catch (PaiementRefuseException | CarteExpireeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Paiement p2 = new Paiement(false);
        try {
            p2.payer(1500.0);
        } catch (PaiementRefuseException | CarteExpireeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Paiement p3 = new Paiement(true);
        try {
            p3.payer(200.0);
        } catch (PaiementRefuseException | CarteExpireeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Paiement p4 = new Paiement(true);
        try {
            p4.payer(2000.0);
        } catch (PaiementRefuseException | CarteExpireeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}