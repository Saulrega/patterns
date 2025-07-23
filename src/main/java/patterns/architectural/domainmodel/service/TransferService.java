package patterns.architectural.domainmodel.service;


import patterns.architectural.domainmodel.exception.BusinessException;
import patterns.architectural.domainmodel.model.BankAccount;

public class TransferService {
    public void transfer(BankAccount from, BankAccount to, double amount) {
        if (from.getAccountId().equals(to.getAccountId())) {
            throw new BusinessException("No se puede transferir a la misma cuenta.");
        }
        from.withdraw(amount);
        to.deposit(amount);
    }
}
