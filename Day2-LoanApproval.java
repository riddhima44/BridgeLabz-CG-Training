
import java.util.Scanner;
public class LoanApproval {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter credit score: ");
        int score = sc.nextInt();
        System.out.print("Enter annual income: ");
        double income = sc.nextDouble();
        System.out.print("Enter debt ratio: ");
        double debtRatio = sc.nextDouble();
        String decision;
        if (score < 0 || score > 900 || income < 0 || debtRatio < 0 || debtRatio > 100) {
            System.out.println("Invalid Input");
            return;
        }
        if (score < 600) {
            decision = "Rejected";
        }
        else if (score >= 750 && debtRatio <= 40) {
            decision = "Approved (Prime 9.0%)";
        }
        else if (score >= 600 && score <= 749 && debtRatio <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        }
        else {
            decision = "Manual Review";
        }
        System.out.println("Loan Decision: " + decision);
    }
}
