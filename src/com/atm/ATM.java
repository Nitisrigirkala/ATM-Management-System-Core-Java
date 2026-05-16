package com.atm;
public class ATM {
    private double balance;
    private double depositAmount;
    private double withdrwanAmount;

    //default contructor;
    public  ATM(){

    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(double depositAmount) {
        this.depositAmount = depositAmount;
    }

    public double getWithdrwanAmount() {
        return withdrwanAmount;
    }

    public void setWithdrwanAmount(double withdrwanAmount) {
        this.withdrwanAmount = withdrwanAmount;
    }
}
