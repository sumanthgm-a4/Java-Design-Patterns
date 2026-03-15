public class Dog implements Animal {
    public Dog() {System.out.println("Dog created");}

    @Override
    public void speak() {
        System.out.println("Woof");
    }

}
