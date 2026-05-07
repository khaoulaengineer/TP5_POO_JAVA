package tp5;
class AgeException extends Exception {
    public AgeException(int age) {
        super("Âge invalide : " + age + " (minimum 18 ans)");
    }
}
class AgeRuntimeException extends RuntimeException {
    public AgeRuntimeException(int age) {
        super("Âge invalide : " + age + " (minimum 18 ans)");
    }
}

public class ComparaisonExceptions {
    public static void verifierAgeChecked(int age) throws AgeException {
        if (age < 18)
            throw new AgeException(age);
        System.out.println("[Checked] Accès autorisé : " + age + " ans");
    }
    public static void verifierAgeUnchecked(int age) {
        if (age < 18)
            throw new AgeRuntimeException(age);
        System.out.println("[Unchecked] Accès autorisé : " + age + " ans");
    }

    public static void main(String[] args) {

        try {
            verifierAgeChecked(20);
            verifierAgeChecked(15);
        } catch (AgeException e) {
            System.out.println("Checked capturée : " + e.getMessage());
        }

        try {
            verifierAgeUnchecked(25);
            verifierAgeUnchecked(12);
        } catch (AgeRuntimeException e) {
            System.out.println("Unchecked capturée : " + e.getMessage());
        }
    }
}