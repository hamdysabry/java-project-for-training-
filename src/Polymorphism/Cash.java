package Polymorphism;

import Abstraction.PaymentMethod;

public class Cash  extends Payment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing cash payment of: " + amount);
    }
    
}
