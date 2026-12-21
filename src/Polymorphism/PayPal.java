package Polymorphism;

import Abstraction.PaymentMethod;

public class PayPal  extends Payment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal payment of: " + amount);
    }
    
}
