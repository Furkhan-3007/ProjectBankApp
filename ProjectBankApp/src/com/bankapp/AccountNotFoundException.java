package com.bankapp;

public class AccountNotFoundException extends Exception {
		public AccountNotFoundException(String message) {
			super(message);
		}
}
