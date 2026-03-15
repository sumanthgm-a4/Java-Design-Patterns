public class Main {
    public static void main(String[] args) {
        Animal animal = AnimalFactory.getAnimal("cat");
        animal.speak();
    }
}
