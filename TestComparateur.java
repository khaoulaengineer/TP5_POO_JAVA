package tp5;
interface Comparateur<T> {
    int comparer(T a, T b);
}

class ComparateurEntier implements Comparateur<Integer> {
    @Override
    public int comparer(Integer a, Integer b) {
        return Integer.compare(a, b);
    }
}

class ComparateurString implements Comparateur<String> {
    @Override
    public int comparer(String a, String b) {
        return Integer.compare(a.length(), b.length());
    }
}

public class TestComparateur {
    public static void main(String[] args) {

        ComparateurEntier ce = new ComparateurEntier();

        System.out.println("── Comparaison d'entiers ──");
        afficherResultat(ce.comparer(10, 20), 10, 20);
        afficherResultat(ce.comparer(30, 15), 30, 15);
        afficherResultat(ce.comparer(7,  7 ), 7,  7 );

        System.out.println("\n── Comparaison de String (longueur) ──");
        ComparateurString cs = new ComparateurString();
        afficherResultatString(cs.comparer("Java", "Python"), "Java", "Python");
        afficherResultatString(cs.comparer("Python", "C"),    "Python", "C");
        afficherResultatString(cs.comparer("Java", "Ruby"),   "Java", "Ruby");
    }

    static void afficherResultat(int res, int a, int b) {
        if (res < 0)
            System.out.println(a + " < " + b);
        else if (res > 0)
            System.out.println(a + " > " + b);
        else
            System.out.println(a + " = " + b);
    }

    static void afficherResultatString(int res, String a, String b) {
        if (res < 0)
            System.out.println("\"" + a + "\" plus court que \"" + b + "\"");
        else if (res > 0)
            System.out.println("\"" + a + "\" plus long que  \"" + b + "\"");
        else
            System.out.println("\"" + a + "\" même longueur que \"" + b + "\"");
    }
}