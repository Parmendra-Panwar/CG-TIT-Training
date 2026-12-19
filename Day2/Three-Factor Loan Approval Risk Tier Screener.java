/*
Three-Factor Loan Approval Risk Tier Screener

At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: 
credit score (0-900), annual income, and monthly debt-to-income percentage. 

Approval rules: score < 600 is Rejected; 
score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; 
score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; 
all other combinations require 'Manual Review'.

Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
1. Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
2. Verdict: Print full decision label.
Problem Requirement
Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.

Sample Input
Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
Sample Output
Loan Decision: Approved (Prime 9.0%)
*/

public class Main {
    public static void main(String[] args) {
        double score = 780;
        double income = 900000;
        double debtRatio = 32;

        if (score < 600)
            System.out.printf("Rejected");
        else if (score >= 750 && debtRatio <= 40)
            System.out.printf("Approved (Prime 9.0%%)");
        else if (score >= 600 && score <= 749 && debtRatio <= 35 && income >= 400000)
            System.out.printf("Approved (Standard 11.5%%)");
        else
            System.out.printf("Manual Review");
    }
}
