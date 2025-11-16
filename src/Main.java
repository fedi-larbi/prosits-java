public class Main {
    public static void main(String[] args) {

        DepartementHashSet dhs = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 20);
        Departement d2 = new Departement(2, "RH", 8);
        Departement d3 = new Departement(3, "Finance", 15);

        dhs.ajouterDepartement(d1);
        dhs.ajouterDepartement(d2);
        dhs.ajouterDepartement(d3);

        dhs.afficherDepartements();

        dhs.trierDepartementsParId();
        dhs.trierDepartementsParNomEtNombreEmployes();
    }
}
