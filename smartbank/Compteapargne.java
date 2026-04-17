package smartbank;
public class Compteapargne extends Compte {
    private double tauxInteret;
    public Compteapargne(String numero, String titulaire, double solde, double tauxInteret) {
        super(numero, titulaire, solde);
        this.tauxInteret = tauxInteret;
    }
    public double getTauxInteret() {
        return tauxInteret;
    }
    public void setTauxInteret(double tauxInteret) {
        this.tauxInteret = tauxInteret;
    }
    public void calculerInteret() {
        double interets = solde * tauxInteret / 100;
        solde += interets;
        System.out.println(interets);
    }
    public void retirer(double montant) {
        if (montant > 0 && solde >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " effectué");
        } else {
            System.out.println("Retrait impossible ");
        }
    }
}
