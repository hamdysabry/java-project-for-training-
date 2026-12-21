import Abstraction.PaymentMethod;
import Inheritance.savingAccount;
import Polymorphism.Cash;
import Polymorphism.CreditCard;
import Polymorphism.PayPal;
import Polymorphism.Payment;
import encapsulation.BankAccount;

public class App {
    public static void main(String[] args) throws Exception {
    //    BankAccount account = new BankAccount("Hamdy", 1000.0);
    //           System.out.println("Account balance: " + account.getBalance());
    //           System.out.println("Account owner: " + account.getOwner());
    //     account.deposit(500.0);
    //     System.out.println("Account balance after deposit: " + account.getBalance());   
    //     account.withdraw(200.0);        
    //     System.out.println("Account balance after withdrawal: " + account.getBalance());
//    savingAccount  savingAccount = new savingAccount("hamdy", 10000);
//    System.out.println("Account balance: " + savingAccount.getBalance());
//    System.out.println("Account owner: " + savingAccount.getOwner());
//    savingAccount.deposit(500.0);
//    System.out.println("Account balance after deposit: " + savingAccount.getBalance());
//    savingAccount.withdraw(200.0);
//     System.out.println("Account balance after withdrawal: " + savingAccount.getBalance());
//     savingAccount.addIntrest();
//     System.out.println("Account balance after adding interest: " + savingAccount.getBalance());
 
PaymentMethod payment1 = new CreditCard();
PaymentMethod payment2 = new PayPal();
PaymentMethod payment3 = new Cash();

payment1.pay(100.0);
payment2.pay(200.0);
payment3.pay(50.0);

CreditCard creditCard = new CreditCard();
creditCard.pay(300.0, 3); // Using the overloaded method for CreditCard

  }
}
