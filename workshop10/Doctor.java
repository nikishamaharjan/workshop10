package workshop10;


/**
 * Write a description of class Doctor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Doctor extends Person
{
    private String specialization;
    private double consultationFee;
    
    public Doctor( int Id, String name , String specialization, double consultationFee)
    {
        super(Id,name);
        this.specialization= specialization;
        this.consultationFee= consultationFee;
    }
    
    
    @Override
    public double calculateSalary()
    {
        return super.calculateSalary() + this.consultationFee;
    }
    
    
    
    
    public double calculateSalary(int emergencyCase)
    {
        int emergencyCaseFee=100;
        double salary=this.calculateSalary()+(emergencyCase*emergencyCaseFee);
        return salary;
        
    }
    
    @Override
    public String toString()
    {
        return (super.toString() +","+ this.specialization);
    }
}
    
