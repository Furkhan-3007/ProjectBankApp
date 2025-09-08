package com.bankapp;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Bank {
	private final Map<Integer, Account> accounts = new HashMap<>();
	
	public Account createAccount(String name, double initialDesposit) throws InvalidAmountException {
		Account acc = new Account(name, initialDesposit);
		accounts.put(acc.getAccountNumber(), acc);
		return acc;
	}
	public Account getAccount(int accountNumber) throws AccountNotFoundException {
		Account acc = accounts.get(accountNumber);
        if (acc == null) throw new AccountNotFoundException("Account not found: " + accountNumber);
        return acc;
	}
	public void deposit(int accountNumber, double amount) throws AccountNotFoundException, InvalidAmountException {
        Account acc = getAccount(accountNumber);
        acc.deposit(amount);
    }
	public void withdraw(int accountNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientFundsException {
        Account acc = getAccount(accountNumber);
        acc.withdraw(amount);
    }

    public void transfer(int fromAccount, int toAccount, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientFundsException {
        Account src = getAccount(fromAccount);
        Account dst = getAccount(toAccount);
        src.transferTo(dst, amount);
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }
}

