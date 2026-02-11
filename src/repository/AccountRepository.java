package repository;

import domain.Account;

import java.util.*;
// To Store Accounts Created
public class AccountRepository {
    private final Map<String, Account> accountsByNumber = new HashMap<>();

    public List<Account> findAll() {
        return new ArrayList<>(accountsByNumber.values());
    }

    public void save(Account account) {
        accountsByNumber.put(account.getAccountNumber(), account);
    }
}
