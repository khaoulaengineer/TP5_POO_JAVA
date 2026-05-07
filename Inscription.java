package tp5;

class EmailInvalideException extends Exception {
    public EmailInvalideException(String email) {
        super("Email invalide : " + email);
    }
}


class AgeInvalideException extends Exception {
    public AgeInvalideException(int age) {
        super("Âge invalide : " + age + " (minimum 18 ans)");
    }
}


public class Inscription {
    public static void inscrire(String email, int age)
            throws EmailInvalideException, AgeInvalideException {
        if (!email.contains("@"))
            throw new EmailInvalideException(email);
        if (age < 18)
            throw new AgeInvalideException(age);
        System.out.println("Inscription réussie pour : " + email);
    }


    public static void main(String[] args) {
        try { inscrire("khaoulaensah.ma", 20); }
        catch (EmailInvalideException | AgeInvalideException e) {
            System.out.println(e.getMessage()); }
        try { inscrire("khaoula@ensah.ma", 16); }
        catch (EmailInvalideException | AgeInvalideException e) {
            System.out.println(e.getMessage()); }
    }
}

