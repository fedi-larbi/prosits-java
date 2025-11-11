public class ZooManagement {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo("Wildlife Park", "Ariana");

        Animal lion = new Animal("Felidae", "Simba", 8, true);
        Animal tiger = new Animal("Felidae", "Shere Khan", 5, true);
        Animal snake = new Animal("Reptilia", "Kaa", 2, false);
        Animal invalidAnimal = new Animal("Test", "Buggy", -3, true);

        Dolphin dolphin = new Dolphin("Delphinidae", "Flipper", 5, true, "Ocean", 35.5f);
        Panguin penguin = new Panguin("Spheniscidae", "Pingu", 3, true, "Antarctic", 50.0f);

        try {
            myZoo.addAnimal(lion);
            myZoo.addAnimal(dolphin);
            myZoo.addAnimal(penguin);
            myZoo.addAnimal(snake); // ❌ devrait déclencher ZooFullException
        } catch (ZooFullException | InvalidAgeException e) {
            System.err.println("Erreur : " + e.getMessage());
        } finally {
            System.out.println("Nombre d’animaux dans le zoo : " + myZoo.toString());
        }

        // Test d’âge invalide
        try {
            myZoo.addAnimal(invalidAnimal);
        } catch (InvalidAgeException | ZooFullException e) {
            System.err.println("Erreur : " + e.getMessage());
        } finally {
            myZoo.displayAnimals();
        }
    }
}
