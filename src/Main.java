import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SavingsAccount account = new SavingsAccount(12345, 1111, 5000);
        ATM atm = new ATMImpl(account);

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (!account.validatePin(pin)) {
            System.out.println("Invalid PIN");
            return;
        }

        while (true) {
            System.out.println("\n1. Withdraw\n2. Deposit\n3. Check Balance\n4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount: ");
                        atm.withdraw(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        atm.deposit(sc.nextDouble());
                        break;

                    case 3:
                        atm.checkBalance();
                        break;

                    case 4:
                        System.out.println("Thank you for using ATM");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice");
                }
            } catch (ATMException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
