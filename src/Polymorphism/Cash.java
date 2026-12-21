package Polymorphism;

public class Cash  extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing cash payment of: " + amount);
    }
    
}
