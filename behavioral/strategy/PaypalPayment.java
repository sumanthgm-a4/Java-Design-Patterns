public class PaypalPayment implements PaymentStrategy{

    @Override
    public void pay() {
        System.out.println("Pay with PayPal");
    }

}
