package com.eteration.simplebanking.model;


public class WithdrawalTransaction extends Transaction {
    public WithdrawalTransaction() {
        super();
    }

    public WithdrawalTransaction(double amount) {
        super(amount);
    }

    @Override
    public void apply(Account account) {
        if (account.getBalance() < getAmount()) {
            throw new InsufficientBalanceException(
                "Cannot withdraw " + getAmount() + " from account " + account.getAccountNumber() +
                " (current balance: " + account.getBalance() + ")"
            );
        }
        account.setBalance(account.getBalance() - getAmount());
    }
}


