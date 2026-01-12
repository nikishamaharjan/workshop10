package workshop10;


/**
 * Write a description of class Nurse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Nurse extends Person
{
    private String shift;
    private double extraAllowance;
    
    public Nurse( int Id, String name,String shift, double extraAllowance)
    {
        super(Id,name);
        this.shift= shift;
        this.extraAllowance=extraAllowance;
    }
    
    @Override
    public double calculateSalary()
    {
        return super.calculateSalary() + this.extraAllowance;
    }
    
    @Override
    public String toString()
    {
        return (super.toString() + this.shift);
    }
}