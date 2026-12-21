package Polymorphism;

public class PayPal  extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal payment of: " + amount);
    }
    
}
