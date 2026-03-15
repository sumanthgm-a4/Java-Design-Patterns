public class Main {
    public static void main(String[] args) {
        PaymentStrategy card = new CreditCardPayment();
        PaymentStrategy paypal = new PaypalPayment();

        card.pay();
        paypal.pay();
    }
}
