package workshop10;


/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingAccount extends Account
{
     public SavingAccount(int accountNo, String holderName, double balance)
     {
        super(accountNo, holderName, balance);
    }
    
     @Override
    public double calculateInterest()
    {
        return super.calculateInterest(); 
    }

    
    public double calculateInterest(double rate)
    {
        return super.calculateInterest() + (getBalance() * rate/100);
    }
    
     public String toString() 
    
    {
       return(super.toString() ); 
    }

    
}