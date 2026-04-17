package smartbank;
public class Testbanque {
    public static void main(String[] args) {
        Compte[] comptes = new Compte[4];
        comptes[0] = new Comptecourant("CC001", "Ahmed", 1000, 500);
        comptes[1] = new Compteapargne("CE001", "Ali", 5000, 2.5);
        comptes[2] = new Comptepremium("CP001", "Mohamed", 10000, 2000);
        comptes[3] = new Comptecourant("CC002", "Hamza", 200, 300);    
        for (int i = 0; i < comptes.length; i++) {
            System.out.println("Compte " + (i+1) );
            comptes[i].afficher();
            System.out.println();
            comptes[i].deposer(100);
            System.out.println("Après dépôt de 100 :");
            comptes[i].afficher();
            System.out.println();
            comptes[i].retirer(300);
            System.out.println("Après retrait de 300 :");
            comptes[i].afficher();
            System.out.println("\n");
        }
        for (Compte compte : comptes) {
            if (compte instanceof Compteapargne) {
                System.out.println("Compte épargne trouvé :");
                compte.afficher();
                Compteapargne ce = (Compteapargne) compte;
                ce.calculerInteret();
                System.out.println("Après calcul des intérêts :");
                ce.afficher();
                System.out.println();
            }
        }
     }      
}
