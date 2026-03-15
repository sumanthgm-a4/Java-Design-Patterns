public class Main {
    void main() {
        MilkDecorator milkCoffee = new MilkDecorator(new SimpleCoffee());

        milkCoffee.cost();
    }
}
