import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {

        System.out.println("=============WELCOME================");
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter bank name:");
        String bankName = scan.nextLine();
        System.out.print("Enter user ID: ");
        int userId = scan.nextInt();
        scan.nextLine();
        System.out.print("Enter user name: ");
        String userName = scan.nextLine();
        System.out.print("Enter account number: ");
        Long accountNumber = scan.nextLong();
        scan.nextLine();
        System.out.print("Enter account type: ");
        String accountType = scan.nextLine();
        System.out.print("Enter opening balance:");
        double openingBalance = scan.nextDouble();
        System.out.println();
        Bank bank = new Bank(
                bankName,
                userId,
                userName,
                accountNumber,
                accountType,
                openingBalance);
        
        int choice;

        do{
        
        System.out.println("=============SELECT YOUR OPTIONS HERE=============");
        System.out.println();
        System.out.println(
            "1. Display Complete Details\n2. Deposit Amount\n3. Withdraw Amount\n4. Check Balance \n5. Display Account Summary\n6. Check Minimum Balance\n0. Exit");
            choice = scan.nextInt();
            switch (choice) {
                case 1:          
                bank.displayBankDetails();
                bank.userDetails();
                bank.displayAccountDetails();
                break;
                case 2:
                     System.out.println("Enter deposit amount: ");
                    double depositAmount = scan.nextDouble();
                    bank.deposit(depositAmount);
                    System.out.println("current balance after deposit: " + bank.checkBalance());
                break;


                case 3:
                    System.out.println("Enter withdraw amount: ");
                    double withdrawAmount = scan.nextInt();
                    bank.withdraw(withdrawAmount);
                    System.out.println("Current balance after withdraw:" + bank.checkBalance());
                break;


                case 4:
                    System.out.println("Current balance: " + bank.checkBalance());
                break;


                case 5:
                    String accountResult = bank.accountSummary();
                System.out.println(accountResult);
                System.out.println();
                break;


                case 6:
                    System.out.println("Enter required minimum balance: ");
                    double minimumBalance = scan.nextDouble();
                    bank.hasMinimumBalance(minimumBalance);

                    boolean minimumBalanceResult = bank.hasMinimumBalance(minimumBalance);

                    if (minimumBalanceResult) {
                        System.out.println("Minimum balance is maintained.");
                    } else {
                        System.out.println("Minimum balance is not maintained.");
                    }
                break;


                case 0:
                    System.out.println("===========THE END============");
                break;
                default:
                    System.out.println("Invalid choice. enter choices from 1 to 5.");

            }     
        }while(choice != 0);
        scan.close();
    }
}
