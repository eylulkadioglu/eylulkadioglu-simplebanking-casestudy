package com.eteration.simplebanking.controller;

import com.eteration.simplebanking.model.*;
import com.eteration.simplebanking.services.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account/v1")
public class AccountController {

    private final AccountService service;
    public AccountController(AccountService service) { this.service = service; }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccount(@PathVariable String accountNumber) {
        return ResponseEntity.ok(service.findAccount(accountNumber));
    }

    //Small helper class to map the JSON amount from requests
    public static class AmountBody { public double amount; public double getAmount(){ return amount; } }

    @PostMapping("/credit/{accountNumber}")
    public ResponseEntity<TransactionStatus> credit(@PathVariable String accountNumber,
                                                    @RequestBody AmountBody body) {
        var trx = new DepositTransaction(body.amount);
        var acc = service.findAccount(accountNumber);
        acc.post(trx);
        return ResponseEntity.ok(TransactionStatus.ok(trx.getApprovalCode()));
    }

    @PostMapping("/debit/{accountNumber}")
    public ResponseEntity<TransactionStatus> debit(@PathVariable String accountNumber,
                                                   @RequestBody AmountBody body) {
        var trx = new WithdrawalTransaction(body.amount);
        var acc = service.findAccount(accountNumber);
        acc.post(trx);
        return ResponseEntity.ok(TransactionStatus.ok(trx.getApprovalCode()));
    }

    public org.springframework.http.ResponseEntity<TransactionStatus>
    credit(String accountNumber, com.eteration.simplebanking.model.DepositTransaction trx) {
        var acc = service.findAccount(accountNumber);
        acc.post(trx);
        return org.springframework.http.ResponseEntity.ok(TransactionStatus.ok(trx.getApprovalCode()));
    }

    public org.springframework.http.ResponseEntity<TransactionStatus>
    debit(String accountNumber, com.eteration.simplebanking.model.WithdrawalTransaction trx) {
        var acc = service.findAccount(accountNumber);
        acc.post(trx);
        return org.springframework.http.ResponseEntity.ok(TransactionStatus.ok(trx.getApprovalCode()));
    }   
}