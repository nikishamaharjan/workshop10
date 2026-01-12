package workshop10;


/**
 * Write a description of class HospitalApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class HospitalApp
{
    public static void main(String [] args)
    {
       Doctor d1= new Doctor(101,"James","General Physician",1000.0);
        System.out.println(d1);
         System.out.println(d1.calculateSalary());
        
        Nurse n1= new Nurse(201,"Any","Day",1000.0);
        System.out.println(n1);
        
        
        System.out.println(n1.calculateSalary());
       
        
        
    }
}