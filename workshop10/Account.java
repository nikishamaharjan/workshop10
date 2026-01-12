package workshop10;


/**
 * Write a description of class Class here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Account
{
    private int accountNo;
    private String holderName;
    private double balance;
    
    public Account(int accountNo, String holderName, double balance)
    {
        this.accountNo= accountNo;
        this.holderName= holderName;
        this.balance= balance;
    }
   

   
    public int getAccountNo() {
        return this.accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public String getHolderName() {
        return this.holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

   
    

   
    @Override
    public String toString() {
        return "Account No: " + accountNo + ", Holder Name: " + holderName + ", Balance: " + balance;
    }
    
    
    public double calculateInterest()
    {
        return this.balance+(0.04 * this.balance);
    }
}

