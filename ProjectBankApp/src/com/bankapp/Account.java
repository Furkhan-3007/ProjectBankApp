package com.bankapp;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Account {
	private static final AtomicInteger ACCOUNT_NUMBER_GENERATOR = new AtomicInteger(1000);
	
	private final int accountNumber;
	private final String accountHolderName;
	private double balance;
	private final List<String> transactions = new ArrayList<String>();
	
	public Account(String name, double initialDesposit) throws InvalidAmountException {
		if (initialDesposit <= 0) {
			throw new InvalidAmountException("Initial deposit must be greater than 0.");
		}
		this.accountNumber = ACCOUNT_NUMBER_GENERATOR.incrementAndGet();
		this.accountHolderName = name;
		this.balance = initialDesposit;
		transactions.add("Account created with initial deposit :" + initialDesposit);
		
	}
	
	public int getAccountNumber() {return accountNumber; }
	public String getAccountHolderName() { return accountHolderName; }
	public double getBalance() { return balance; }
	public List<String> getTransactions() { return transactions; }
	
	public synchronized void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Deposit amount must be greater than 0.");
        balance += amount;
        transactions.add("Deposited: " + amount + " | Balance: " + balance);
    }

    public synchronized void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) throw new InvalidAmountException("Withdrawal amount must be greater than 0.");
        if (amount > balance) throw new InsufficientFundsException("Insufficient funds: current balance " + balance);
        balance -= amount;
        transactions.add("Withdrew: " + amount + " | Balance: " + balance);
    }

    public synchronized void transferTo(Account toAccount, double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (toAccount == null) throw new IllegalArgumentException("Destination account cannot be null.");
        if (amount <= 0) throw new InvalidAmountException("Transfer amount must be greater than 0.");
        if (amount > balance) throw new InsufficientFundsException("Insufficient funds for transfer: current balance " + balance);

        this.balance -= amount;
        toAccount.balance += amount;

        this.transactions.add("Transferred " + amount + " to account " + toAccount.accountNumber + " | Balance: " + this.balance);
        toAccount.transactions.add("Received " + amount + " from account " + this.accountNumber + " | Balance: " + toAccount.balance);
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber=" + accountNumber +
                ", name='" + accountHolderName + '\'' +
                ", balance=" + balance +
                '}';
    }
}

