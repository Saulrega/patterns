package patterns.architectural.domainmodel.model;


import patterns.architectural.domainmodel.exception.BusinessException;

public class BankAccount {
    private final String accountId;
    private double balance;

    public BankAccount(String accountId, double initialBalance) {
        this.accountId = accountId;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new BusinessException("El depósito debe ser mayor a cero.");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new BusinessException("El retiro debe ser mayor a cero.");
        if (amount > balance) throw new BusinessException("Fondos insuficientes.");
        balance -= amount;
    }

    public double getBalance() { return balance; }
    public String getAccountId() { return accountId; }
}
