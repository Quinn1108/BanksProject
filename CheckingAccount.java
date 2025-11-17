
/**
 * Functions as a checking account, has a minimum balance and overdraft fee.
 * assume all inputs are non-negative
 *
 * @author Navaal + Linda
 * @version 10/19/25
 */
public class CheckingAccount extends Account {
    private final double minBalance = 100;
    private final double overdraft = 25;

    /**
     * Constructor
     */
    public CheckingAccount(double balance){
        super(balance);
        if (balance < minBalance)
        {
            throw new IllegalArgumentException ("sorry, the balance needs to be at least $100.");
        }
    }

    /**
     * Withdraw method:denies if withdrawal > balance + overdraft window
     * If withdrawls causes balance to fall below minBalance, apply overdraft fee.
     * @param amount the number taking out
     */
    public void withdraw(double amount) {
        double current = getBalance();
        if(amount > current) {
            System.out.println("Withdrawal Denied. Insufficient balance.");
            return;
        }
        balance -= amount;
        if(balance < minBalance) {
            balance -= overdraft;
            System.out.println("Balance is low. Overdraft fee was charged.");
        } 
    }

    /**
     * string representation for checking account
     */
    public  String toString() {
        return "Checking account num: " + getAccount() 
        + " Balance: $" + getBalance() + " Minimum balance: " + minBalance
        + " Overdraft fee: " +overdraft;
    }
}