package tp5;
class AuthentificationException extends Exception {
    public AuthentificationException() {
        super("Identifiants incorrects");
    }
}


public class Auth {
    public static void login(String username, String password)
            throws AuthentificationException {
        if (!"admin".equals(username) || !"ensah".equals(password))
            throw new AuthentificationException();
        System.out.println("Connexion réussie : " + username);
    }


    public static void main(String[] args) {
        try { login("admin", "wrong"); }
        catch (AuthentificationException e) {
            System.out.println("Erreur : " + e.getMessage()); }
    }
}


