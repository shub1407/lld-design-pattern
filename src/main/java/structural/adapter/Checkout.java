package structural.adapter;

public class Checkout {
    PaymentProcessor paymentProcessor;
    Checkout(PaymentProcessor paymentProcessor)
    {
        this.paymentProcessor = paymentProcessor;
    }

    void checkout(double amount){
        System.out.println("Order is processing-------");

        paymentProcessor.pay(amount);
    }
}
