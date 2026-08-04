package com.bank.model;

public class SavingAccount extends BankAccount{

    public SavingAccount(String accountNumber,
                          double balance,
                          Customer customer) {
        super(accountNumber, balance, customer);

    }


    @Override
    public void deposit(double amount) {
        double balance=getBalance();
        balance +=amount;
        setBalance(balance);
    }
    @Override
    public void withdraw(double amount) {
        if(getBalance()>=amount){
        setBalance(getBalance()-amount);}
        else{
            System.out.println("Insufficent balance");
        }

    }
}
