import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter bank name:");
        String bankName = scan.nextLine();
        System.out.print("Enter user ID: " );
        int userId = scan.nextInt();
        scan.nextLine();
        System.out.print("Enter user name: ");
        String userName = scan.nextLine();
        System.out.print("Enter account number: " );
        Long accountNumber = scan.nextLong();
        scan.nextLine();
        System.out.print("Enter account type: ");
        String accountType = scan.nextLine();
        System.out.print("Enter opening balance:");
        double openingBalance = scan.nextDouble();

        Bank bank = new Bank(
            bankName, 
            userId, 
            userName, 
            accountNumber, 
            accountType, 
            openingBalance);

        bank.displayBankDetails();
        bank.userDetails();
        bank.displayAccountDetails();
        bank.accountSummary();

        String accountResult = bank.accountSummary();
        System.out.println(accountResult);
        
        System.out.println("Enter required minimum balance: ");
        double minimumBalance = scan.nextDouble();
        bank.hasMinimumBalance(minimumBalance);

        boolean minimumBalanceResult = bank.hasMinimumBalance(minimumBalance);
        
        if(minimumBalanceResult){
            System.out.println("Minimum balance is maintained.");
        }else{
            System.out.println("Minimum balance is not maintained.");
        }
        scan.close();
    }
}
