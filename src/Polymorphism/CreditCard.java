package Polymorphism;

import Abstraction.PaymentMethod;

public class CreditCard extends Payment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing credit card payment of: " + amount);
    }
    
    public void pay(double amount, int installments) {
        System.out.println("Paid " + amount + " using Credit Card in " + installments + " installments");
    }
}
