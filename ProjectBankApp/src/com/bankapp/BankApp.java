package com.bankapp;

import java.util.Scanner;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	        Bank bank = new Bank();
	        Scanner scanner = new Scanner(System.in);
	        boolean running = true;

	        while (running) {
	            printMenu();
	            System.out.print("Enter choice: ");
	            String line = scanner.nextLine().trim();
	            int choice;
	            try {
	                choice = Integer.parseInt(line);
	            } catch (NumberFormatException e) {
	                System.out.println("Please enter a valid number.");
	                continue;
	            }

	            try {
	                switch (choice) {
	                    case 1:
	                        System.out.print("Enter account holder name: ");
	                        String name = scanner.nextLine().trim();
	                        System.out.print("Enter initial deposit (> 0): ");
	                        double init = Double.parseDouble(scanner.nextLine().trim());
	                        Account created = bank.createAccount(name, init);
	                        System.out.println("✅ Account created! Account Number: " + created.getAccountNumber());
	                        break;

	                    case 2:
	                        System.out.print("Enter account number: ");
	                        int accNum = Integer.parseInt(scanner.nextLine().trim());
	                        System.out.print("Enter deposit amount: ");
	                        double depAmt = Double.parseDouble(scanner.nextLine().trim());
	                        bank.deposit(accNum, depAmt);
	                        System.out.println("✅ Deposit successful. New balance: " + bank.getAccount(accNum).getBalance());
	                        break;

	                    case 3:
	                        System.out.print("Enter account number: ");
	                        int withAcc = Integer.parseInt(scanner.nextLine().trim());
	                        System.out.print("Enter amount to withdraw: ");
	                        double wAmt = Double.parseDouble(scanner.nextLine().trim());
	                        bank.withdraw(withAcc, wAmt);
	                        System.out.println("✅ Withdrawal successful. New balance: " + bank.getAccount(withAcc).getBalance());
	                        break;

	                    case 4:
	                        System.out.print("Enter source account number: ");
	                        int from = Integer.parseInt(scanner.nextLine().trim());
	                        System.out.print("Enter destination account number: ");
	                        int to = Integer.parseInt(scanner.nextLine().trim());
	                        System.out.print("Enter amount to transfer: ");
	                        double tAmt = Double.parseDouble(scanner.nextLine().trim());
	                        bank.transfer(from, to, tAmt);
	                        System.out.println("✅ Transfer successful.");
	                        System.out.println("Source balance: " + bank.getAccount(from).getBalance());
	                        System.out.println("Destination balance: " + bank.getAccount(to).getBalance());
	                        break;

	                    case 5:
	                        System.out.print("Enter account number: ");
	                        int checkAcc = Integer.parseInt(scanner.nextLine().trim());
	                        System.out.println("Balance: " + bank.getAccount(checkAcc).getBalance());
	                        System.out.print("Show transaction history? (y/n): ");
	                        String y = scanner.nextLine().trim();
	                        if ("y".equalsIgnoreCase(y)) {
	                            System.out.println("Transactions:");
	                            bank.getAccount(checkAcc).getTransactions().forEach(System.out::println);
	                        }
	                        break;

	                    case 6:
	                        System.out.println("--- All Accounts ---");
	                        bank.getAllAccounts().forEach(System.out::println);
	                        break;

	                    case 7:
	                        running = false;
	                        System.out.println("Thank you for Choosing our Bank!Have a Nice Day");
	                        break;

	                    default:
	                        System.out.println("Invalid choice. Try again.");
	                }
	            } catch (AccountNotFoundException | InvalidAmountException | InsufficientFundsException e) {
	                System.out.println("Error: " + e.getMessage());
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid number format. Please try again.");
	            } catch (Exception e) {
	                System.out.println("Unexpected error: " + e.getMessage());
	            }
	        }

	        scanner.close();
	    }
	private static void printMenu() {
        System.out.println("\n----- Bank Menu -----");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Check Balance");
        System.out.println("6. Show All Accounts");
        System.out.println("7. Exit");
        System.out.println("---------------------");

	}

}
