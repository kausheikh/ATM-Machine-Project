public interface ATM {
    void withdraw(double amount) throws ATMException;
    void deposit(double amount);
    void checkBalance();
}
