package smartbank;
public class Compte {
    protected String numero;
    protected String titulaire;
    protected double solde;
    public Compte(String numero, String titulaire, double solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
    }
    public String getNumero() {
        return numero;
    }
    public String getTitulaire() {
        return titulaire;
    }
    public double getSolde() {
        return solde;
    }
    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }
    public void setSolde(double solde) {
        this.solde = solde;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println(montant);
        } else {
            System.out.println("Montant invalide");
        }
    }
    public void retirer(double montant) {
        if (montant > 0 && solde >= montant) {
            solde -= montant;
            System.out.println(montant);
        } else {
            System.out.println("Solde insuffisant");
        }
    }
    public void afficher() {
        System.out.println("Numéro : " + numero);
        System.out.println("Titulaire : " + titulaire);
        System.out.println(" Solde : " + solde );

    }
}