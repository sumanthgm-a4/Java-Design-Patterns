public class Cat implements Animal {
    public Cat() {System.out.println("Cat created");}

    @Override
    public void speak() {
        System.out.println("Meow :3");
    }

}
