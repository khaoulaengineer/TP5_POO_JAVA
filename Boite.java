package tp5;

public class Boite<T> {
    private T contenu;

    public void setContenu(T contenu) {
        this.contenu = contenu;
    }

    public T getContenu() {
        return contenu;
    }

    public static void main(String[] args) {
        Boite<String> boiteTexte = new Boite<>();
        boiteTexte.setContenu("Bonjour Java !");
        System.out.println("Contenu (String)  : " + boiteTexte.getContenu());

        Boite<Integer> boiteEntier = new Boite<>();
        boiteEntier.setContenu(42);
        System.out.println("Contenu (Integer) : " + boiteEntier.getContenu());


        Boite<Double> boiteDouble = new Boite<>();
        boiteDouble.setContenu(3.14);
        System.out.println("Contenu (Double)  : " + boiteDouble.getContenu());
    }
}