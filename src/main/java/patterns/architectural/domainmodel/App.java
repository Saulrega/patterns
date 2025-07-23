package patterns.architectural.domainmodel;


import patterns.architectural.domainmodel.model.BankAccount;
import patterns.architectural.domainmodel.service.TransferService;

public class App {
    public static void main(String[] args) {
        BankAccount cuenta1 = new BankAccount("A123", 1000);
        BankAccount cuenta2 = new BankAccount("B456", 500);

        TransferService transfer = new TransferService();
        transfer.transfer(cuenta1, cuenta2, 200);

        System.out.println("Saldo cuenta1: " + cuenta1.getBalance());
        System.out.println("Saldo cuenta2: " + cuenta2.getBalance());
    }
}
