package structural.adapter;

public class RazorpayAdapter implements PaymentProcessor{
    RazorpayOldAPI razorpayOldAPI;
    RazorpayAdapter(RazorpayOldAPI razorpayOldAPI)
    {
        this.razorpayOldAPI = razorpayOldAPI;
    }
    @Override
    public void pay(double amount) {
        razorpayOldAPI.makePayment(amount);
    }
}
