package tp5;

public class Machine {
    private boolean etatINI = false;


    public void demarrer() {
        if (etatINI) {
            throw new IllegalStateException("La machine est déjà en marche (ON).");
        }
        etatINI = true;
        System.out.println("Votre Machine Est démarrée.");
    }


    public void arreter() {
        etatINI = false;
        System.out.println("Votr Machine Est arrêtée.");
    }


    public static void main(String[] args) {
        Machine m = new Machine();
        m.demarrer();
        try {
            m.demarrer();
        } catch (IllegalStateException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

