import java.util.HashMap;
import java.util.Scanner;

public class BankAccountManagementSystem {
    private static HashMap<String, BankAccount> accounts = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Bank Account Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String holder = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    accounts.put(accNo, new BankAccount(accNo, holder, balance));
                    System.out.println("✅ Account created successfully!");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();
                    if (accounts.containsKey(accNo)) {
                        System.out.print("Enter Amount to Deposit: ");
                        double dep = sc.nextDouble();
                        accounts.get(accNo).deposit(dep);
                        System.out.println("✅ Deposit successful!");
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();
                    if (accounts.containsKey(accNo)) {
                        System.out.print("Enter Amount to Withdraw: ");
                        double wd = sc.nextDouble();
                        accounts.get(accNo).withdraw(wd);
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();
                    if (accounts.containsKey(accNo)) {
                        System.out.println("Current Balance: " + accounts.get(accNo).getBalance());
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();
                    if (accounts.containsKey(accNo)) {
                        accounts.get(accNo).printTransactions();
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 6:
                    System.out.println("👋 Thank you for using the system!");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
