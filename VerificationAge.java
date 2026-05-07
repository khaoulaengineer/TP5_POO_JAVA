package tp5;
public class VerificationAge {
    public static void verifierAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Âge invalide : " + age + " (minimum 18 ans).");
        }
        System.out.println("Accès autorisé (âge : " + age + ").");
    }
    public static void main(String[] args) {
        try {
            verifierAge(20);
            verifierAge(9);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}


