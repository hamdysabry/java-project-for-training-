import Inheritance.savingAccount;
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
   savingAccount  savingAccount = new savingAccount("hamdy", 10000);
   System.out.println("Account balance: " + savingAccount.getBalance());
   System.out.println("Account owner: " + savingAccount.getOwner());
   savingAccount.deposit(500.0);
   System.out.println("Account balance after deposit: " + savingAccount.getBalance());
   savingAccount.withdraw(200.0);
    System.out.println("Account balance after withdrawal: " + savingAccount.getBalance());
    savingAccount.addIntrest();
    System.out.println("Account balance after adding interest: " + savingAccount.getBalance());
 }
}
