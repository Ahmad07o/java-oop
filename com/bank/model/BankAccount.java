package com.bank.model;

public  abstract class BankAccount {

    private String accountNumber;
    private double balance;
    private Customer customer;

    public BankAccount(String accountNumber,double balance,Customer customer){
        this.accountNumber=accountNumber;
        this.balance=balance;
        this.customer=customer;

    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public String getAccountNumber(){
        return accountNumber;
    }
    public double getBalance(){
        return balance;
    }
    public Customer getCustomer(){
        return customer;
    }
    protected void setBalance(double balance) {
        this.balance = balance;
    }


}
