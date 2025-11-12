import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {

    private final List<Employe> employes = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        // Empêcher les doublons par id
        if (!rechercherEmploye(e)) {
            employes.add(e);
        } else {
            System.out.println("⚠️ Employé avec id=" + e.getId() + " déjà existant. Ajout ignoré.");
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
        // grâce à equals/hashCode basé sur id
        return employes.contains(t);
    }

    @Override
    public void supprimerEmploye(Employe t) {
        boolean removed = employes.remove(t);
        if (!removed) {
            System.out.println("ℹ️ Aucun employé supprimé (introuvable).");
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
        // s'appuie sur Comparable<Employe> (id)
        Collections.sort(employes);
    }

    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        // Comparator: nomDepartement (A→Z, insensible à la casse), puis grade (croissant), puis nom (A→Z, insensible à la casse)
        Comparator<Employe> cmp = Comparator
                .comparing(Employe::getNomDepartement, String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt(Employe::getGrade)
                .thenComparing(Employe::getNom, String.CASE_INSENSITIVE_ORDER);

        employes.sort(cmp);
    }

    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> res = new ArrayList<>();
        if (nomDepartement == null) return res;

        for (Employe e : employes) {
            if (e.getNomDepartement() != null && e.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                res.add(e);
            }
        }
        return res;
    }

    // Méthode utilitaire (facultative) pour obtenir la liste (lecture seule)
    public List<Employe> getEmployes() {
        return List.copyOf(employes);
    }
}
