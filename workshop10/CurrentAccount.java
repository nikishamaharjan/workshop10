package workshop10;


/**
 * Write a description of class CurrentAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CurrentAccount extends Account
{
    public CurrentAccount(int accountNo, String holderName, double balance)
    {
        super(accountNo, holderName, balance);
    }

    // Overridden method
    @Override
    public double calculateInterest() {
        return super.calculateInterest(); // lower interest
    }

    // Overloaded method
    public double calculateInterest(double rate) 
    {
        return super.calculateInterest() + (getBalance() * rate/100);
    }
    
    public String toString() 
    
    {
       return super.toString(); 
    }

}