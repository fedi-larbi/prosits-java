import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Ajouts
        Employe e1 = new Employe(1, "Trabelsi", "Mouna", "RH", 3);
        Employe e2 = new Employe(2, "Khaled", "Fares", "IT", 1);
        Employe e3 = new Employe(3, "BenAli", "Sami", "IT", 2);
        Employe e4 = new Employe(4, "Amira", "Nesrine", "Comptabilite", 2);
        Employe e5 = new Employe(5, "Zied", "Amine", "IT", 2);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);
        societe.ajouterEmploye(e5);

        // Doublon (même id & nom → equals vrai)
        Employe doublon = new Employe(3, "BenAli", "AutrePrenom", "AutreDep", 9);
        societe.ajouterEmploye(doublon);

        System.out.println("\n=== Liste initiale ===");
        societe.displayEmploye();

        // Recherche par nom
        System.out.println("\nRecherche par nom 'Khaled' : " + societe.rechercherEmploye("Khaled"));
        System.out.println("Recherche par nom 'Inconnu' : " + societe.rechercherEmploye("Inconnu"));

        // Recherche par instance (equals: id & nom)
        Employe probe = new Employe(2, "Khaled", "X", "Y", 99);
        System.out.println("\nRecherche par instance (id=2 & nom='Khaled') : " + societe.rechercherEmploye(probe));

        // Tri par id
        societe.trierEmployeParId();
        System.out.println("\n=== Tri par id ===");
        societe.displayEmploye();

        // Tri par Département, puis Grade, puis Nom
        societe.trierEmployeParNomDépartementEtGrade();
        System.out.println("\n=== Tri par Département, puis Grade, puis Nom ===");
        societe.displayEmploye();

        // Suppression (via equals id&nom)
        societe.supprimerEmploye(probe);
        System.out.println("\n=== Après suppression de (id=2, nom='Khaled') ===");
        societe.displayEmploye();
    }
}
