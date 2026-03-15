public class PaymentAdapter implements PaymentProcessor {

    private OldPaymentSystem oldSystem = new OldPaymentSystem();

    public void pay() {
        oldSystem.makePayment();
    }
}