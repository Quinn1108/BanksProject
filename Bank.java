
/**
 *  maintains a collection of accounts. It should be able to add directly an account to its collection, 
 *  look for an account given its unique account number, print all accounts, and calculate all available funds 
 *  (total of funds across all checking and saving accounts in the bank.)
 *  assume all inputs are non-negative
 *
 * @author Linda + Navaal
 * @version 2025.10.16
 */
public class Bank
{
    // instance variables - replace the example below with your own
    private Account[] collection;
    private int fund;
    private int count;

    /**
     * Constructor for objects of class Bank
     */
    public Bank()
    {
        collection = new Account[7];
        count = 0;
        fund = 0;
    }

    /**
     * adding account
     * @param a the account adding
     */
    public void addAccount(Account a)
    {
        if (count == collection.length)
        {
            throw new IllegalArgumentException ("sorry, the bank is full.");
        }
        collection[count] = a;
        count ++;
    }

    /**
     * look for an account given its unique account number
     * 
     * @param  x  account number
     */
    public String findAcc(int x) {
        
        for (int i = 0; i < this.count; i++) {
            if (i == x) {
                return collection[i].toString();
            }
        }
        return "not found";
    }

    /**
     * getter for funds
     */
    public double getFund()
    {
        double fund = 0;
        for (int i = 0; i < this.count; i++) {
            fund += collection[i].getBalance();
        }
        return fund;
    }

    /**
     * a method to be used for printing the account.
     * 
     */
    public String toString()
    {
        String report = "~~~~~~~~~~~~~~~~~~~~~~~~~\n";
        report += "This bank currently manages "+ count +" accounts: \n";
        for (int i = 0;i < count;i++)
        {
            report += collection[i].toString() +"\n";
        }
        report += "~~~~~~~~~~~~~~~~~~~~~~~~~~~ Total Funds:" + this.getFund();
        return report;
    }
}