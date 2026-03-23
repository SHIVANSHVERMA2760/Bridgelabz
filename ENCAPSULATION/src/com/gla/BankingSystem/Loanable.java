package com.gla.ENCAPSULATION.BankingSystem;
public interface Loanable 
{
    void applyForLoan(double amount);
    boolean calculateLoanEligibility();
}