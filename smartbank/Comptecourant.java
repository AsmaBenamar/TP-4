package smartbank ;
public class Comptecourant extends Compte {
    private double decouvertAutorise;
    public Comptecourant(String numero, String titulaire, double solde, double decouvertAutorise) {
        super(numero, titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }
    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }
    public void setDecouvertAutorise(double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }
    public void retirer(double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            solde -= montant;
            System.out.println( montant );
        } else {
            System.out.println("Retrait impossible : dépassement du découvert autorisé ou montant invalide");
        }
    }
    public void afficher() {
        super.afficher();
        System.out.println("Découvert autorisé : " + decouvertAutorise );
    }
}
