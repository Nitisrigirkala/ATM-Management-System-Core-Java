package com.atm;

import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;


public class AtmOperationImpl implements AtmOperationInterf {
    ATM atm=new ATM();
    Map<Integer, String> ministmt = new HashMap<>();
    int transactionId = 1;


    @Override
    public void viewBalance() {
        System.out.println("Available Balance is : "+atm.getBalance());
    }

    @Override
    public void withdrawAmount(double withdrawAmount) throws InsufficientBalanceException {
        if (withdrawAmount % 500 == 0) {
            if (withdrawAmount <= atm.getBalance()) {

                ministmt.put(transactionId++, LocalDateTime.now() + " : " + withdrawAmount + " Amount withdrawn");

                System.out.println(withdrawAmount + " Collect the Cash");
                atm.setBalance(atm.getBalance() - withdrawAmount);
                viewBalance();

            } else {
                throw new InsufficientBalanceException("Insufficient Balance !!");
            }
        } else {
            System.out.println("Please enter the amount in multiple of 500");
        }
    }

    @Override
    public void depositAmount(double depositAmount) {
        ministmt.put(transactionId++, LocalDateTime.now() + " : " + depositAmount + " Amount Deposited");
        System.out.println(depositAmount+ "Deposited Sucessfully !!");
        atm.setBalance(atm.getBalance()+depositAmount);
        viewBalance();


    }

    @Override
    public void viewMiniStatement() {
        for (Map.Entry<Integer, String> m : ministmt.entrySet()) {
            System.out.println(m.getKey() + " : " + m.getValue());
        }
    }
}
