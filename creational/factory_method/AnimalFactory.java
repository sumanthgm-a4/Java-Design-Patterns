public class AnimalFactory {
    public static Animal getAnimal(String animalType) {
        if (animalType.equals("dog")) return new Dog();
        if (animalType.equals("cat")) return new Cat();
        return null;
    }
}
