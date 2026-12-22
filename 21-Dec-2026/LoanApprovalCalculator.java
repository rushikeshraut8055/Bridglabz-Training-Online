
public class LoanApprovalCalculator {
    public static void main(String[] args) {

        int creditScore = 780;
        double income = 900000;
        double debtRatio = 32;

        if (creditScore < 600) {

            System.out.println("Loan Decision: Rejected");

        } else if (creditScore >= 750 && debtRatio <= 40) {

            System.out.println("Loan Decision: Approved (Prime 9.0%)");

        } else if (creditScore >= 600 &&
                   creditScore <= 749 &&
                   debtRatio <= 35 &&
                   income >= 400000) {

            System.out.println("Loan Decision: Approved (Standard 11.5%)");

        } else {

            System.out.println("Loan Decision: Manual Review");
        }
    }
}
