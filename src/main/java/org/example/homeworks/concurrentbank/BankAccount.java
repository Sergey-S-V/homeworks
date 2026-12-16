package org.example.homeworks.concurrentbank;

import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private final int id;
    private long balance;

    final ReentrantLock lock = new ReentrantLock();

    BankAccount(int id, long balance) {
        this.id = id;
        this.balance = balance;
    }

    public void deposit(long amount) {
        lock.lock();
        try {
            balance += amount;
        } finally {
            lock.unlock();
        }
    }

    public void withdraw(long amount) {
        lock.lock();
        try {
            balance -= amount;
        } finally {
            lock.unlock();
        }
    }

    public long getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    public int getId() {
        return id;
    }
}