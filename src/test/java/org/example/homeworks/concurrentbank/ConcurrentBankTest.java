package org.example.homeworks.concurrentbank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConcurrentBankTest {

    @Test
    void shouldHandleConcurrentOperations() throws InterruptedException {
        ConcurrentBank bank = new ConcurrentBank();

        BankAccount account1 = bank.createAccount(100_000);
        BankAccount account2 = bank.createAccount(100_000);

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                account1.deposit(1);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                account1.withdraw(1);
            }
        });

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                bank.transfer(account1, account2, 1);
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                bank.transfer(account2, account1, 1);
            }
        });

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        assertEquals(100_000, account1.getBalance());
        assertEquals(100_000, account2.getBalance());
        assertEquals(200_000, bank.getTotalBalance());
    }
}