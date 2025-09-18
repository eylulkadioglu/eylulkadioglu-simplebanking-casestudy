package com.eteration.simplebanking.services;

import com.eteration.simplebanking.model.Account;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AccountService {

    private final Map<String, Account> store = new ConcurrentHashMap<>();

    public Account findAccount(String accountNumber) {
        return store.computeIfAbsent(accountNumber, n -> new Account("Unknown", n));
    }

}
