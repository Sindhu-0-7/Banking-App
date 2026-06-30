package banking.app;

import banking.exceptions.*;

public class BankAccount {
	private int accountNumber;
	private String accountHolder;
	private double balance;
	
	static final double DAILY_LIMIT =50000;

	public BankAccount(int accountNumber, String accountHolder, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public String getAccountHolder() {
		return accountHolder;
	}

	public double getBalance() {
		return balance;
	}

	public static double getDailyLimit() {
		return DAILY_LIMIT;
	}
	
	public void deposit(double amount) throws InvalideAmountException{
		if (amount<= 0)
			throw new InvalideAmountException("Deposit amount" + "must be greater than zero ");
		
		balance += amount;
		System.out.println("Deposit successful");
		System.out.println(" current Balance "+ balance);
	}
	
	public void withdraw(double amount) throws InsufficientBalanceException, InvalideAmountException, DailyLimitExceedsException{
		if(amount<=0)
			throw new InvalideAmountException("withdraw amount must be greater than Zero");
		if(amount > DAILY_LIMIT)
			throw new DailyLimitExceedsException("Daily limit Exceeded");
		
		balance += amount;
		System.out.println("Withdraw of Rs "+ amount + "successful");
		System.out.println("current balance is "+ balance);
		
	}
	public void transfer(BankAccount reciever, double amount) throws InvalideAmountException, InsufficientBalanceException, DailyLimitExceedsException{
		
		withdraw(amount);
		reciever.balance += amount;
		System.out.println("Transfer Successful");
	}
	
	public void display() {
		System.out.println("----------------------------------------------");
		System.out.println("Account No "+ accountNumber+ "\n Account Holder "+ accountHolder + "\n Balance "+balance);
	}
	}

