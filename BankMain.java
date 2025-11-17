
/**
 * Tester for Bank functionality.
 *
 * @author Navaal + Linda
 * @version 10/19/25
 */
public class BankMain
{
        
    /**
     * a regular testing sets
     */
    public static void regularTesting() 
    {
        System.out.println("testing constructor");
        System.out.println("Creating bank.");
        Bank bank = new Bank();
        System.out.println(bank.toString());
        //testing for getFund method
        bank.getFund();
        
        //testing constructor for checking account, didn't test for balance below 100 because it will lead to an exception
        //testing for double input
        CheckingAccount c2 = new CheckingAccount(101.5);
        System.out.println(c2.toString());
        //testing for getAccount method
        System.out.println("expecting 0" + c2.getAccount());
        //testing for getBalance method
        System.out.println("expecting 101.5" + c2.getBalance());
        //testing for integer input
        CheckingAccount c3 = new CheckingAccount(105);
        System.out.println(c3.toString());
        //testing for large input
        CheckingAccount c4 = new CheckingAccount(3000);
        System.out.println(c4.toString());
        //adding them to bank
        bank.addAccount(c2);
        bank.addAccount(c3);
        bank.addAccount(c4);

        //testing constructor for savings account
        SavingsAccount s2 = new SavingsAccount(101.5);//testing for double input
        System.out.println(s2.toString());
        //testing for integer input
        SavingsAccount s3 = new SavingsAccount(105);
        System.out.println(s3.toString());
        //testing for getAccount method
        System.out.println("expecting 4" + s3.getAccount());
        //testing for getBalance method
        System.out.println("expecting 105" + s3.getBalance());
        //testing for large input
        SavingsAccount s4 = new SavingsAccount(3000);
        System.out.println(s4.toString()); 
        SavingsAccount s5 = new SavingsAccount(2000);
        System.out.println(s5.toString());
        //adding them to bank
        bank.addAccount(s2);
        bank.addAccount(s3);
        bank.addAccount(s4);
        bank.addAccount(s5);
        
        System.out.println(bank.toString());
        
        // Test deposit method
        c2.deposit(104.5); //testing for double input of checking account
        System.out.println("[Depositing 104.5 into Checking #2. Should print Acct#0, Bal=206, Min=$100, Overdraft = $25 ]" +  c2.toString());
        //testing for double input of savings account
        s2.deposit(104.5); 
        System.out.println("[Depositing 104.5 into Saving #2. Should print Acct#3, Bal=206, intRat = 0.5]" +  s2.toString());

        // Test withdraw method

        //testing for input of checking account
        System.out.println("Withdrawing $10.5 from Checking Account #2.");
        c2.withdraw(10.5); //testing for double input of checking account
        System.out.println(c2.toString() + " Should print Acct#0, Bal=195.5, Min=$100, Overdraft = $25");

        //testing for input that triggers the overdraft fee
        System.out.println("Withdrawing $96 from Checking Account #2. Triggers Overdraft: ");
        c2.withdraw(96);
        System.out.println("Expected: Balance is low. Overdraft fee was charged.");
        System.out.println(c2.toString() + " Should print Acct#0, Bal= 74.5, Min=$100, Overdraft = $25");

        //testing for input that triggers the failed withdrawal
        System.out.println("Withdrawing $75 from Checking Account #2. Triggers Overdraft: ");
        c2.withdraw(75);
        System.out.println("expecting Withdrawal Denied. Insufficient balance.");
        System.out.println(c2.toString() + " Should print Acct#0, Bal=74.5, Min=$100, Overdraft = $25");

        //testing for large input 
        System.out.println("Withdrawing $2000 from Checking Account #4."); 
        c4.withdraw(2000); 
        System.out.println(c4.toString() + " Should print Acct#2, Bal= 1000, Min=$100, Overdraft = $25");

       //testing for input of saving account
        System.out.println("Withdrawing $10.5 from Savings Account #2.");
        s2.withdraw(10.5); //testing for double input of savings account
        System.out.println(s2.toString() + " Should print Acct#3, Bal= 195.5, intRat = 0.5");

        //testing for input that triggers the failed withdrawal
        System.out.println("Withdrawing $196 from Savings Account #2.");
        s2.withdraw(196); 
        System.out.println("expecting Withdrawal Denied. Insufficient balance.");
        System.out.println(s2.toString() + " Should print Acct#3, Bal=195.5, intRat=0.5");
        //testing for double inputs of applyInterest
        s2.applyInterest();
        System.out.println(s2.toString() + " Should print Acct#5, Bal= 293.25, intRat=0.5");

        //testing for large input 
        System.out.println("Withdrawing $2000 from Savings Account #4.");
        s4.withdraw(2000); 
        System.out.println(s4.toString() + " Should print Acct#5, Bal=1000, intRat=0.5");
        
        //testing for large inputs of applyInterest
        s4.applyInterest();
        System.out.println(s4.toString() + " Should print Acct#5, Bal= 1500 , intRat=0.5");
        
        //testing for zero of applyInterest
        SavingsAccount s7 = new SavingsAccount(0);
        s7.applyInterest();
        System.out.println(s7.toString() + " Should print Acct#8, Bal= 0 , intRat=0.5");
        
        /*testing for methods in bank
        testing for findaccount  method
        */
        System.out.println("Expecting:" + s4.toString() + " " + bank.findAcc(5));
        
        //testing fot inputs not in the bank
        System.out.println("Expecting: Not an account" + bank.findAcc(7));
        
        //testing for getfund method
        System.out.println("Expecting: 7230" + bank.getFund());


        System.out.println(bank.toString());
    }
        
    /**
     * testing for accounts out of bank capacity
     */
    public static void firstException() 
    {
        System.out.println("testing constructor");
        System.out.println("Creating bank.");
        Bank bank = new Bank();
        System.out.println(bank.toString());
        
        //testing constructor for checking account, didn't test for balance below 100 because it will lead to an exception
        
        CheckingAccount c2 = new CheckingAccount(101.5);//testing for double input
        System.out.println(c2.toString());
        //testing for integer input
        CheckingAccount c3 = new CheckingAccount(105);
        System.out.println(c3.toString());
        //testing for large input
        CheckingAccount c4 = new CheckingAccount(3000);
        System.out.println(c4.toString());
        
        //adding them to bank
        bank.addAccount(c2);
        bank.addAccount(c3);
        bank.addAccount(c4);

        //testing constructor for savings account
        SavingsAccount s2 = new SavingsAccount(101.5);//testing for double input
        System.out.println(s2.toString());
        //testing for integer input
        SavingsAccount s3 = new SavingsAccount(105);
        System.out.println(s3.toString());
        //testing for large input
        SavingsAccount s4 = new SavingsAccount(3000);
        System.out.println(s4.toString()); 
        SavingsAccount s5 = new SavingsAccount(2000);
        System.out.println(s5.toString());
        //testing for out of capacity input
        SavingsAccount s6 = new SavingsAccount(2000);
        System.out.println(s6.toString());
        //adding them to bank
        bank.addAccount(s2);
        bank.addAccount(s3);
        bank.addAccount(s4);
        bank.addAccount(s5);
        System.out.println("expecting exception: sorry, the bank is full.");
        bank.addAccount(s6);
    }
    
    /**
     * testing for creating checking account with balance below minimum
     */
    public static void secondException() {
        System.out.println("testing constructor");
        System.out.println("Creating bank.");
        Bank bank = new Bank();
        System.out.println(bank.toString());
        //testing for inputs below minimum balance
        System.out.println("Expecting sorry, the balance needs to be at least $100.");
        CheckingAccount c5 = new CheckingAccount(99);
        bank.addAccount(c5);
    }
    
    public static void main(String[] args) {
        /*I have three different sets of tests because it is physically to test all of them at the same time, 
        *I have to comment out one of the tests because the program crashes;
        */
        regularTesting();
        //firstException();
        secondException();
    }
    
    
    
}