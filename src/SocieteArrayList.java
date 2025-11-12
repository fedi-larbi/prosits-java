import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {

    private final List<Employe> employes = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        // Empêche l'ajout si un employé "égal" (id & nom) existe déjà
        if (!rechercherEmploye(e)) {
            employes.add(e);
        } else {
            System.out.println("⚠️ Employé déjà existant (même id & nom). Ajout ignoré: " + e);
        }
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        if (nom == null) return false;
        for (Employe e : employes) {
            if (e.getNom() != null && e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe t) {
        // Utilise equals (id & nom) redéfini dans Employe
        return employes.contains(t);
    }

    @Override
    public void supprimerEmploye(Employe t) {
        boolean removed = employes.remove(t);
        if (!removed) {
            System.out.println("ℹ️ Aucun employé supprimé (introuvable via equals id&nom).");
        }
    }

    @Override
    public void displayEmploye() {
        if (employes.isEmpty()) {
            System.out.println("Aucun employé à afficher.");
            return;
        }
        for (Employe e : employes) {
            System.out.println(e);
        }
    }

    @Override
    public void trierEmployeParId() {
        // Tri naturel (Comparable) → par id
        Collections.sort(employes);
    }

    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        // Comparator: département (A→Z, insensible casse), puis grade (croissant), puis nom (A→Z)
        Comparator<Employe> cmp = Comparator
                .comparing(Employe::getNomDepartement, String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt(Employe::getGrade)
                .thenComparing(Employe::getNom, String.CASE_INSENSITIVE_ORDER);

        employes.sort(cmp);
    }

    // (Optionnel) Accès en lecture seule à la liste
    public List<Employe> getEmployes() {
        return List.copyOf(employes);
    }
}
