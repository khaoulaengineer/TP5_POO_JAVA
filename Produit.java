package tp5;
class StockInsuffisantException extends Exception {


    public StockInsuffisantException(int stock, int demande) {
        super("Stock insuffisant : stock=" + stock + ", demandé=" + demande);
    }
}


public class Produit {
    private String nom;
    private int stock;


    public Produit(String nom, int stock) {
        this.nom = nom; this.stock = stock;
    }


    public void retirerDuStock(int quantite) throws StockInsuffisantException {
        if (quantite > stock)
            throw new StockInsuffisantException(stock, quantite);
        stock -= quantite;
        System.out.println(quantite + " unité(s) retirée(s). Stock restant : " + stock);
    }
}


