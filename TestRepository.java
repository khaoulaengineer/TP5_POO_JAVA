package tp5;

import java.util.ArrayList;
import java.util.List;

class Repository<T> {
    private List<T> stockage = new ArrayList<>();

    public void save(T obj) {
        stockage.add(obj);
        System.out.println("Sauvegardé : " + obj);
    }

    public List<T> findAll() {
        return stockage;
    }

    public int count() {
        return stockage.size();
    }
}

class User {
    private String nom;
    private String email;

    public User(String nom, String email) {
        this.nom   = nom;
        this.email = email;
    }

    @Override
    public String toString() {
        return "User(" + nom + ", " + email + ")";
    }
}

class UserRepository extends Repository<User> {
    public void afficherTous() {
        System.out.println("── Liste des utilisateurs ──");
        for (User u : findAll())
            System.out.println("  " + u);
        System.out.println("Total : " + count());
    }
}
public class TestRepository {
    public static void main(String[] args) {

        UserRepository repo = new UserRepository();
        repo.save(new User("Khaoula", "khaoula@ensah.ma"));
        repo.save(new User("Adam",    "adam@ensah.ma"));
        repo.save(new User("Sara",    "sara@ensah.ma"));

        System.out.println();
        repo.afficherTous();
    }
}