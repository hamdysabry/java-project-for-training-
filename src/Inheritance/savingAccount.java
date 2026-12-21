package Inheritance;

import encapsulation.BankAccount;

public class savingAccount extends BankAccount{

    public savingAccount(String owner, double balance) {
        super(owner, balance);
    }

    public void addIntrest()
    {
        double interest = getBalance()* 0.05;
        System.out.println("Interest added: " + interest);
        deposit(interest);
    }
}
