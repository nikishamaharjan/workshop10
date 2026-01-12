package workshop10;


/**
 * Write a description of class ManagementStudent here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ManagementStudent extends Student
{
    
    
    public ManagementStudent(int rollNo, String name, int marks) 
   {
        super(rollNo, name, marks);
    }
    
    
     
    public String calculateResult()
    {
         if(super.getMarks()>=40)
        {
            return"Pass";
        }
        else
        {
            return"Fail";
        }
    }
    
    public String calculateResult(int graceMarks)
    {
        if((getMarks()+ graceMarks)>=40)
        {
            return"Pass";
        }
        else
        {
            return"Fail";
        }
    }
    
    @Override
    public String toString ()
    {
        return(super.toString() );
    }
    
}