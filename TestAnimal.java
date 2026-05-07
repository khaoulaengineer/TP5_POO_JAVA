package tp5;

class Animal<T> {
    T nom;

    public Animal(T nom) {
        this.nom = nom;
    }

    public void afficher() {
        System.out.println("Animal : " + nom);
    }
}

class Chien extends Animal<String> {

    public Chien(String nom) {
        super(nom);
    }

    public void aboyer() {
        System.out.println(nom + " : Wouf wouf !");
    }
}
public class TestAnimal {
    public static void main(String[] args) {

        System.out.println("── Animal<String> ──");
        Animal<String> a1 = new Animal<>("Lion");
        a1.afficher();

        System.out.println("\n── Animal<Integer> ──");
        Animal<Integer> a2 = new Animal<>(7);
        a2.afficher();

        System.out.println("\n── Chien (Animal<String>) ──");
        Chien c1 = new Chien("Rex");
        c1.afficher();
        c1.aboyer();

        Chien c2 = new Chien("Max");
        c2.afficher();
        c2.aboyer();
    }
}