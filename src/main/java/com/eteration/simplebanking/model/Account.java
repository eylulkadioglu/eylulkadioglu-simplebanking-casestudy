package com.eteration.simplebanking.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private String owner;
    private String accountNumber;
    private double balance;
    private Instant createDate;
    private List<Transaction> transactions;

    public Account() {
        this.createDate = Instant.now();
        this.transactions = new ArrayList<>();
    }

    public Account(String owner, String accountNumber) {
        this();
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    // Apply a transaction to this account
    public void post(Transaction transaction) {
        transaction.apply(this);   // deposit or withdrawal logic
        transactions.add(transaction);
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Instant getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Instant createDate) {
        this.createDate = createDate;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public void deposit(double amount) {
        DepositTransaction tx = new DepositTransaction(amount);
        post(tx);
    }

    public void withdraw(double amount) {
        WithdrawalTransaction tx = new WithdrawalTransaction(amount);
        post(tx);
    }

    @Override
    public String toString() {
        return "Account{owner='" + owner + "', accountNumber='" + accountNumber
                + "', balance=" + balance + "}";
    }
}
