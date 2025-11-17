
/**
 * Write a description of class Account here.
 * assume all inputs are non-negative
 * @author Linda + Navaal
 * @version 2025.10.22
 */
public abstract class Account 
{
    protected static int globalnum = 0;
    protected int accNum;
    protected double balance;
    
    /**
     * Constructor for objects of class Account
     */
    public Account(double balance)
    {
        this.accNum = globalnum;
        globalnum ++;
        this.balance = balance;  
    }

    /**
     * a method for depositing an amount to the account
     * assume all inputs are non-negative int
     * @param  x  deposit amount
     */
    public void deposit(double x)
    {
      balance += x;  
    }
    
    /**
     * a method for withdrawing an amount from the account
     * assume all inputs are non-negative int
     * @param  x  withdraw amount
     */
    public abstract void withdraw(double x);
    
    /**
     * getter for account number
     */
    public int getAccount()
    {
        return accNum;
    }
    
    /**
     * getter for balance
     */
    public double getBalance()
    {
        return balance;
    }
    
    /**
     * a method to be used for printing the account.
     * 
     */
    public abstract String toString();
}