import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DepartementHashSet implements IDepartement<Departement> {

    private Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        departements.add(d);
        System.out.println("Département ajouté : " + d);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement))
                return true;
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        if (departements.remove(d))
            System.out.println("Département supprimé : " + d);
        else
            System.out.println("Département introuvable !");
    }

    @Override
    public void afficherDepartements() {
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParId() {
        ArrayList<Departement> list = new ArrayList<>(departements);
        Collections.sort(list, Comparator.comparingInt(Departement::getId));
        System.out.println("Tri par ID :");
        list.forEach(System.out::println);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        ArrayList<Departement> list = new ArrayList<>(departements);
        list.sort(Comparator
                .comparing(Departement::getNomDepartement)
                .thenComparing(Departement::getNombreEmployes)
        );
        System.out.println("Tri par nom et nombre d'employés :");
        list.forEach(System.out::println);
    }
}
