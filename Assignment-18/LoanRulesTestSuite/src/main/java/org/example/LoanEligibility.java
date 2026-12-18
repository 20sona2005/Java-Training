
package org.example;

public class LoanEligibility {

    // Rule 1: Credit Score
    public boolean isCreditScoreEligible(int creditScore) {
        if (creditScore < 300 || creditScore > 900) {
            throw new IllegalArgumentException("Invalid credit score");
        }
        return creditScore >= 650;
    }

    // Rule 2: Age
    public boolean isAgeEligible(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Invalid age");
        }
        return age >= 21 && age <= 60;
    }

    // Rule 3: Monthly Income
    public boolean isIncomeEligible(double monthlyIncome) {
        if (monthlyIncome < 0) {
            throw new IllegalArgumentException("Invalid income");
        }
        return monthlyIncome >= 25000;
    }

    // Rule 4: Employment Duration
    public boolean isEmploymentEligible(int years) {
        if (years < 0) {
            throw new IllegalArgumentException("Invalid employment duration");
        }
        return years >= 1;
    }

    // Rule 5: Existing Loans
    public boolean isExistingLoansEligible(int loanCount) {
        if (loanCount < 0) {
            throw new IllegalArgumentException("Invalid loan count");
        }
        return loanCount <= 2;
    }

    // Rule 6: Loan Amount
    public boolean isLoanAmountEligible(double loanAmount) {
        if (loanAmount <= 0) {
            throw new IllegalArgumentException("Invalid loan amount");
        }
        return loanAmount <= 1000000;
    }
}

