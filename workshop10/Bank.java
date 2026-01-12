package workshop10;


/**
 * Write a description of class Bank here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bank
{
     public static void main(String[] args) {

        SavingAccount s1 = new SavingAccount(101, "Rahul", 50000);
        System.out.println(s1);
        System.out.println(s1.calculateInterest());

        CurrentAccount c1 =new CurrentAccount(201, "Anita", 80000);
        System.out.println(c1);
        
        
       System.out.println(c1.calculateInterest());

    }
}