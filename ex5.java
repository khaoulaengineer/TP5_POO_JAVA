package tp5;

public class ex5 {
    public static double racineCarree(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("Impossible de calculer la racine carrée d'un nombre négatif : " + x);
        }
        return Math.sqrt(x);
    }


        public static void main (String[]args){
            try {
                System.out.println(racineCarree(16));
                System.out.println(racineCarree(-16));
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }

}