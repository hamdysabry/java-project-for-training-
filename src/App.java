import encapsulation.BankAccount;

public class App {
    public static void main(String[] args) throws Exception {
       BankAccount account = new BankAccount("Hamdy", 1000.0);
              System.out.println("Account balance: " + account.getBalance());
              System.out.println("Account owner: " + account.getOwner());
        account.deposit(500.0);
        System.out.println("Account balance after deposit: " + account.getBalance());   
        account.withdraw(200.0);        
        System.out.println("Account balance after withdrawal: " + account.getBalance());
    }
}
