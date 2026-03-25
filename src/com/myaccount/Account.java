/**
 *  Java program to withdraw money and to take deposit from account.
 */
package com.myaccount;

/**
 * Account class.
 */
public class Account {

    // Fields of Account.
    String accountNumber;
    String accountType;
    long amount;

    // Method to withdraw money.
    public boolean withdrawAmount (long amt) {

        // Condition.
        if (amt > amount) {

            // False if not enough money to withdraw.
            return false;

        } else {

            // Withdrawal.
            amount = amount - amt;

            // True if money were withdrawn.
            return true;
        }
    }

    // Method to deposit money to account.
    public boolean depositMoney (long amt) {

        // Condition.
        if (amt > 0) {

            // Placing money to account.
            amount = amount + amt;

            // True if amt bigger than 0.
            return true;

        } else {

            // False if amount smaller than 0.
            return false;
        }
    }


    // Entry point for JVM
    public static void main(String[] args) {

        // Creating an account object.
        Account account = new Account();

        // Initializing object.
        account.accountNumber = "32_123";
        account.accountType = "Business";
        account.amount = 100_000L;

        // Printing all variables.
        System.out.println("Account number: " + account.accountNumber + ", account type: " + account.accountType + ", amount: " + account.amount);

        // Withdraw 50_000;
        account.withdrawAmount(50000L);

        // Printing all variables.
        System.out.println("After 1st withdrawal account number: " + account.accountNumber + ", account type: " + account.accountType + ", amount: " + account.amount);

        // Withdraw 20_000.
        account.withdrawAmount(20000L);

        // Printing all variables.
        System.out.println("After 2st withdrawal account number: " + account.accountNumber + ", account type: " + account.accountType + ", amount: " + account.amount);

        // Placing money to account.
        account.depositMoney(80_000);

        // Printing all variables.
        System.out.println("After deposit account number: " + account.accountNumber + ", account type: " + account.accountType + ", amount: " + account.amount);

    }
}