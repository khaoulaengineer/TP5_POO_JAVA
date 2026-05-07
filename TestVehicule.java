package tp5;

class Vehicule<T> {
    T vitesse;

    public Vehicule(T vitesse) {
        this.vitesse = vitesse;
    }

    public void afficher() {
        System.out.println("Vitesse max : " + vitesse);
    }
}

class Voiture<T> extends Vehicule<T> {
    private String marque;

    public Voiture(String marque, T vitesse) {
        super(vitesse);
        this.marque = marque;
    }

    @Override
    public void afficher() {
        System.out.println(marque + " — vitesse max : " + vitesse);
    }
}
public class TestVehicule {
    public static void main(String[] args) {

        Voiture<Integer> v1 = new Voiture<>("Toyota", 180);
        v1.afficher();

        Voiture<Double> v2 = new Voiture<>("Ferrari", 320.5);
        v2.afficher();

        Voiture<String> v3 = new Voiture<>("Vélo", "30 km/h");
        v3.afficher();
    }
}