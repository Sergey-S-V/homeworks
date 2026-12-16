package org.example.homeworks.concurrentbank;

import java.util.ArrayList;
import java.util.List;

public class ConcurrentBank {

    private final List<BankAccount> accounts = new ArrayList<>();

    public synchronized BankAccount createAccount(long balance) {
        BankAccount account = new BankAccount(accounts.size() + 1, balance);

        accounts.add(account);
        return account;
    }

    public void transfer(BankAccount from, BankAccount to, long amount) {
        BankAccount first = from.getId() < to.getId() ? from : to;
        BankAccount second = first == from ? to : from;

        first.lock.lock();
        second.lock.lock();

        try {
            from.withdraw(amount);
            to.deposit(amount);
        } finally {
            second.lock.unlock();
            first.lock.unlock();
        }
    }

    public synchronized long getTotalBalance() {
        accounts.forEach(account -> account.lock.lock());

        try {
            return accounts.stream()
                    .mapToLong(BankAccount::getBalance)
                    .sum();
        } finally {
            accounts.forEach(account -> account.lock.unlock());
        }
    }
}