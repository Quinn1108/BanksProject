

/**
 * Functions as a Savings Account. Earns interest, no overdraft fee
 * assume all inputs are non-negative
 * @author Navaal + Linda
 * @version 10/19/25
 */
public class SavingsAccount extends Account {
   private final double intRate = 0.5; // monthly
   
   public SavingsAccount(double balance) {
       super(balance);
   }
   
   /**
    * Withdraw method: must deny withdrawal if amount is more than balance
    * @param amount the amount withdrawing
    */
   public void withdraw(double amount) {
       if (amount > balance) {
           System.out.println("Withdrawl Denied. Insufficient balance.");
           return;
       }
       balance -= amount;
   }
   
   /**
    * Applies monthly interest.
    */
   public void applyInterest() {
       balance += getBalance() * intRate;
   }
   
   /**
    * string representation for saving account
    */
   public String toString() {
       return "Savings account num: " + getAccount()
       + " Balance: $" + getBalance() + " Interest rate: " + intRate;
   }
}