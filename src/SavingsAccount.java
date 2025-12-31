public class SavingsAccount extends Account {

    public SavingsAccount(int accNo, int pin, double balance) {
        super(accNo, pin, balance);
    }

    public void withdraw(double amount) throws ATMException {
        if (amount > balance) {
            throw new ATMException("Insufficient Balance");
        }
        balance -= amount;
    }
}
