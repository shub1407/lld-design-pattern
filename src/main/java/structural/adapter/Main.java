package structural.adapter;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new StripePayment();
        Checkout checkout = new Checkout(paymentProcessor);

        checkout.checkout(100);

        // it'll give the error as not possible since checkout expects payment processor
        // RazorpayOldAPI razorpayOldAPI = new RazorpayOldAPI();
        // Checkout checkout1 = new Checkout(RazorpayOldAPI);

        RazorpayOldAPI razorpayOldAPI = new RazorpayOldAPI();
        PaymentProcessor paymentProcessor1 = new RazorpayAdapter(razorpayOldAPI);
        Checkout checkout1 = new Checkout(paymentProcessor1);
        checkout1.checkout(200);


    }
}
