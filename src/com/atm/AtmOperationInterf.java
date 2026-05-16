package com.atm;

public interface AtmOperationInterf {
    public void viewBalance();
    void withdrawAmount(double withdrawAmount) throws InsufficientBalanceException;
    public void depositAmount(double depositAmount);
    public void viewMiniStatement();
}
