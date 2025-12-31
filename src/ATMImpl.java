public class ATMImpl implements ATM {
    private SavingsAccount account;

    public ATMImpl(SavingsAccount account) {
        this.account = account;
    }

    @Override
    public void withdraw(double amount) throws ATMException {
        account.withdraw(amount);
        System.out.println("Withdrawal Successful");
    }

    @Override
    public void deposit(double amount) {
        account.balance += amount;
        System.out.println("Deposit Successful");
    }

    @Override
    public void checkBalance() {
        System.out.println("Current Balance: " + account.getBalance());
    }
}
