package structural.adapter;

public class StripePayment implements PaymentProcessor{
    @Override
    public void pay(double amount){
        System.out.println("Payment successful using stripe Service amount: "+amount);
    }
}
