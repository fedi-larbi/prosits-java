public class ZooManagement {
    public static void main(String[] args) {
        // Test existing functionality
        Animal lion = new Animal();
        lion.setName("Simba");
        lion.setAge(8);
        lion.setFamily("cats");
        lion.setMammal(true);

        Zoo myZoo = new Zoo("Wildlife Park", "Ariana");


        aquatic aquatic = new aquatic();
        Terrestrial terrestrial = new Terrestrial();
        Dolphin dolphin = new Dolphin("Delphinidae", "Flipper", 5, true, "Ocean", 35.5f);
        Panguin penguin = new Panguin("Spheniscidae", "Pingu", 3, true, "Antarctic", 50.0f);


        System.out.println("=== toString() outputs ===");
        System.out.println("Aquatic: " + aquatic);
        System.out.println("Terrestrial: " + terrestrial);
        System.out.println("Dolphin: " + dolphin);
        System.out.println("Penguin: " + penguin);


        System.out.println("\n=== swim() method ===");
        aquatic.swim();
        dolphin.swim();
        penguin.swim();

        myZoo.addAnimal(dolphin);
        myZoo.addAnimal(penguin);
        myZoo.displayAnimals();
    }
}