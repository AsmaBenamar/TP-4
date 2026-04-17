package smartbank;
public class Comptepremium extends Compte {
    private double plafondRetrait;
    public Comptepremium(String numero, String titulaire, double solde, double plafondRetrait) {
        super(numero, titulaire, solde);
        this.plafondRetrait = plafondRetrait;
    }
    public double getPlafondRetrait() {
        return plafondRetrait;
    }
    public void setPlafondRetrait(double plafondRetrait) {
        this.plafondRetrait = plafondRetrait;
    }
    public void retirer(double montant) {
        if (montant > 0 && montant <= plafondRetrait && solde >= montant) {
            solde -= montant;
            System.out.println(montant );
        } else if (montant > plafondRetrait) {
            System.out.println("Retrait impossible");
        } else {
            System.out.println("Retrait impossible ou solde insuffisant ");
        }
    }
}
