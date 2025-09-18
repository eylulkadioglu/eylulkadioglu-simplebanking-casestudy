package com.eteration.simplebanking.model;

public class BillPaymentTransaction extends Transaction {
    private String payee;

    public BillPaymentTransaction() {
        super();
    }

    public BillPaymentTransaction(double amount, String payee) {
        super(amount);
        this.payee = payee;
    }

    @Override
    public void apply(Account account) {
        if (account.getBalance() < getAmount()) {
            throw new InsufficientBalanceException("Insufficient funds for bill payment");
        }
        account.setBalance(account.getBalance() - getAmount());
    }

    public String getPayee() { return payee; }
    public void setPayee(String payee) { this.payee = payee; }

    @Override
    public String toString() {
        return "BillPaymentTransaction{payee='" + payee + "', amount=" + getAmount() + "}";
    }
}
