package com.atm;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        AtmOperationInterf op = new AtmOperationImpl();

        int atmnumber = 12345;
        int atmpin = 123;
        int attempts = 0;

        Scanner in = new Scanner(System.in);

        System.out.println("Welcome to ATM Machine !!!");

        while (attempts < 3) {

            System.out.println("Enter Atm number:");
            int atmNumber = in.nextInt();

            System.out.println("Enter Pin:");
            int pin = in.nextInt();

            if ((atmnumber == atmNumber) && (atmpin == pin)) {

                System.out.println("Login Successful!");

                while (true) {
                    System.out.println("1.View Available Balance\n2.Withdraw Amount\n3.Deposit Amount\n4.View Ministatement\n5.Exit");
                    System.out.println("Enter Choice:");

                    int ch = in.nextInt();

                    if (ch == 1) {
                        op.viewBalance();

                    }else if (ch == 2) {
                        try {
                            System.out.println("Enter amount to withdraw:");
                            double withdrawAmount = in.nextDouble();
                            op.withdrawAmount(withdrawAmount);

                        } catch (InsufficientBalanceException e) {
                            System.out.println(e.getMessage());

                        } catch (InputMismatchException e) {
                            System.out.println("Please enter numbers only.");
                            in.nextLine();
                        }
                    } else if (ch == 3) {
                        try {
                            System.out.println("Enter Amount to Deposit:");
                            double depositAmount = in.nextDouble();
                            op.depositAmount(depositAmount);

                        } catch (InputMismatchException e) {
                            System.out.println("Please enter numbers only.");
                            in.nextLine();
                        }
                    } else if (ch == 4) {
                        op.viewMiniStatement();

                    } else if (ch == 5) {
                        System.out.println("Collect your ATM card\nThank you for using ATM Machine");
                        System.exit(0);

                    } else {
                        System.out.println("Please enter correct choice");
                    }
                }

            } else {
                attempts++;
                System.out.println("Incorrect ATM Number or Pin");
                System.out.println("Attempts left: " + (3 - attempts));
            }
        }

        System.out.println("Card blocked due to 3 wrong attempts.");
        System.exit(0);
    }
}