package com.jdk;

public class Bank {
	private int accountNo;
    private String holderName;
    private double balance;
    private String branch;

    // No Argument Constructor
    public Bank() {

    }

    // Getter and Setter Methods

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    // toString Method

    @Override
    public String toString() {
        return "Bank [accountNo=" + accountNo
                + ", holderName=" + holderName
                + ", balance=" + balance
                + ", branch=" + branch + "]";
    }
}

