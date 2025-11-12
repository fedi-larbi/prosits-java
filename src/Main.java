import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Ajout d’employés
        societe.ajouterEmploye(new Employe(3, "BenAli", "Sami", "IT", 2));
        societe.ajouterEmploye(new Employe(1, "Trabelsi", "Mouna", "RH", 3));
        societe.ajouterEmploye(new Employe(2, "Khaled", "Fares", "IT", 1));
        societe.ajouterEmploye(new Employe(5, "Amira", "Nesrine", "Comptabilite", 2));
        societe.ajouterEmploye(new Employe(4, "Zied", "Amine", "IT", 2));

        // Tentative de doublon (même id)
        societe.ajouterEmploye(new Employe(3, "Dup", "Test", "IT", 5));

        System.out.println("\n=== Liste initiale ===");
        societe.displayEmploye();

        // Recherche par nom
        System.out.println("\nRecherche par nom 'Khaled' : " + societe.rechercherEmploye("Khaled"));
        System.out.println("Recherche par nom 'Inconnu' : " + societe.rechercherEmploye("Inconnu"));

        // Recherche par instance (id)
        Employe eTest = new Employe(2, "Khaled", "Fares", "IT", 1);
        System.out.println("\nRecherche par instance (id=2) : " + societe.rechercherEmploye(eTest));

        // Tri naturel par id
        societe.trierEmployeParId();
        System.out.println("\n=== Tri par id ===");
        societe.displayEmploye();

        // Tri personnalisé: département, grade, nom
        societe.trierEmployeParNomDépartementEtGrade();
        System.out.println("\n=== Tri par Département, puis Grade, puis Nom ===");
        societe.displayEmploye();

        // Recherche avancée par département
        List<Employe> itList = societe.rechercherParDepartement("IT");
        System.out.println("\n=== Employés du département 'IT' ===");
        for (Employe e : itList) {
            System.out.println(e);
        }

        // Suppression
        societe.supprimerEmploye(eTest);
        System.out.println("\n=== Après suppression de l'employé id=2 ===");
        societe.displayEmploye();
    }
}
