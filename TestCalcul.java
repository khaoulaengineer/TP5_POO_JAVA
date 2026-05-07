package tp5;
interface Calcul<T> {
    T addition(T a, T b);
}
class CalculEntier implements Calcul<Integer> {
    @Override
    public Integer addition(Integer a, Integer b) {
        return a + b;
    }
}

class CalculDouble implements Calcul<Double> {
    @Override
    public Double addition(Double a, Double b) {
        return a + b;
    }
}
public class TestCalcul {
    public static void main(String[] args) {
        CalculEntier ce = new CalculEntier();
        System.out.println("Addition entiers  : " + ce.addition(5, 3));
        CalculDouble cd = new CalculDouble();
        System.out.println("Addition doubles  : " + cd.addition(2.5, 1.5));
        int    r1 = ce.addition(10, 20);
        double r2 = cd.addition(3.14, 1.86);
        System.out.println("10 + 20           : " + r1);
        System.out.println("3.14 + 1.86       : " + r2);
    }
}